package tiketbus;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 * Dashboard Admin (CRUD): Rute/Armada, Jadwal (waktu, harga, kapasitas),
 * Rekap & Transaksi member, dan Kelola Admin.
 * Dibuat murni dengan kode (tanpa Form Editor) supaya bisa langsung ditempel.
 */
public class AdminForm extends JFrame {

    private final int idAdmin;
    private final String namaAdmin;

    // ===== Tab Rute =====
    private final DefaultTableModel mdlRute = modelBaru("ID", "Asal", "Tujuan", "Armada", "Kelas");
    private final JTable tblRute = new JTable(mdlRute);
    private final JTextField txtAsal = new JTextField(18);
    private final JTextField txtTujuan = new JTextField(18);
    private final JTextField txtArmada = new JTextField(18);
    private final JComboBox<String> cmbKelas = new JComboBox<>(new String[]{"Ekonomi", "Bisnis", "Eksekutif"});

    // ===== Tab Jadwal =====
    private final DefaultTableModel mdlJadwal = modelBaru("ID Jadwal", "Rute", "Armada", "Tanggal", "Sesi",
            "Harga Dasar", "Biaya Tambahan", "Total Tarif", "Kapasitas", "Terisi");
    private final JTable tblJadwal = new JTable(mdlJadwal);
    private final JComboBox<String> cmbRuteJadwal = new JComboBox<>();
    private final List<Integer> idRuteList = new ArrayList<>();
    private final JTextField txtTanggal = new JTextField(12);
    private final JComboBox<String> cmbSesi = new JComboBox<>(new String[]{"Pagi", "Siang", "Malam"});
    private final JTextField txtHargaDasar = new JTextField(12);
    private final JTextField txtBiayaTambahan = new JTextField(12);
    private final JTextField txtKapasitas = new JTextField(12);

    // ===== Tab Rekap & Transaksi =====
    private final DefaultTableModel mdlRekap = modelBaru("ID User", "Username", "Nama", "Pesanan Aktif",
            "Dibatalkan", "Total Bayar");
    private final JTable tblRekap = new JTable(mdlRekap);
    private final DefaultTableModel mdlTransaksi = modelBaru("ID Pesan", "Member", "Rute", "Tanggal", "Sesi",
            "Kursi", "Total Bayar", "Status", "Waktu Pesan");
    private final JTable tblTransaksi = new JTable(mdlTransaksi);
    private final JComboBox<String> cmbFilterStatus = new JComboBox<>(new String[]{"Semua", "Aktif", "Dibatalkan"});
    private final JLabel lblRingkasan = new JLabel(" ");

    // ===== Tab Admin =====
    private final DefaultTableModel mdlAdmin = modelBaru("ID", "Username", "Nama Lengkap", "No HP");
    private final JTable tblAdmin = new JTable(mdlAdmin);
    private final JTextField txtAdmUser = new JTextField(16);
    private final JPasswordField txtAdmPass = new JPasswordField(16);
    private final JTextField txtAdmNama = new JTextField(16);
    private final JTextField txtAdmHp = new JTextField(16);

    public AdminForm() {
        this(0, "Admin");
    }

    public AdminForm(int idAdmin, String namaAdmin) {
        this.idAdmin = idAdmin;
        this.namaAdmin = namaAdmin;
        setTitle("Dashboard Admin - " + namaAdmin);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 620);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Rute / Armada", buatTabRute());
        tabs.addTab("Jadwal, Waktu & Harga", buatTabJadwal());
        tabs.addTab("Rekap & Transaksi Member", buatTabTransaksi());
        tabs.addTab("Kelola Admin", buatTabAdmin());

        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });
        JPanel atas = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        atas.add(new JLabel("Login sebagai: " + namaAdmin + "   "));
        atas.add(btnLogout);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(atas, BorderLayout.NORTH);
        getContentPane().add(tabs, BorderLayout.CENTER);

        isiComboDariEnum(cmbKelas, "rute", "kelas");
        isiComboDariEnum(cmbSesi, "jadwal", "sesi_waktu");
        muatRute();
        muatComboRute();
        muatJadwal();
        muatRekap();
        muatTransaksi();
        muatAdmin();
    }

    // =====================================================================
    //  UTIL
    // =====================================================================
    private static DefaultTableModel modelBaru(String... kolom) {
        return new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
    }

    private void isiModel(DefaultTableModel m, String sql, Object... params) {
        m.setRowCount(0);
        try (Connection c = KoneksiDB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData md = rs.getMetaData();
                int n = md.getColumnCount();
                while (rs.next()) {
                    Object[] row = new Object[n];
                    for (int i = 0; i < n; i++) {
                        row[i] = rs.getObject(i + 1);
                    }
                    m.addRow(row);
                }
            }
        } catch (SQLException ex) {
            pesan("Gagal memuat data: " + ex.getMessage());
        }
    }

    /** Jalankan INSERT/UPDATE/DELETE. Return true bila berhasil. */
    private boolean eksekusi(String sql, Object... params) {
        try (Connection c = KoneksiDB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            ps.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException ex) {
            pesan("Data tidak bisa diproses karena terkait data lain / duplikat.\n(" + ex.getMessage() + ")");
        } catch (SQLException ex) {
            pesan("Gagal: " + ex.getMessage());
        }
        return false;
    }

    private int hitung(String sql, Object... params) {
        try (Connection c = KoneksiDB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException ex) {
            pesan("Gagal menghitung: " + ex.getMessage());
            return -1;
        }
    }

    /**
     * Kalau kolom di database bertipe ENUM, isi pilihan combo otomatis dari nilai ENUM itu
     * (supaya persis sama dengan database). Kalau bukan ENUM, pilihan bawaan dipakai.
     */
    private void isiComboDariEnum(JComboBox<String> combo, String tabel, String kolom) {
        String sql = "SELECT COLUMN_TYPE FROM INFORMATION_SCHEMA.COLUMNS "
                + "WHERE TABLE_SCHEMA = DATABASE() AND TABLE_NAME = ? AND COLUMN_NAME = ?";
        try (Connection c = KoneksiDB.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, tabel);
            ps.setString(2, kolom);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String tipe = rs.getString(1);
                    if (tipe != null && tipe.toLowerCase().startsWith("enum(")) {
                        String isi = tipe.substring(5, tipe.length() - 1);
                        combo.removeAllItems();
                        for (String nilai : isi.split(",")) {
                            combo.addItem(nilai.trim().replaceAll("^'|'$", ""));
                        }
                        combo.setEditable(false);
                    }
                }
            }
        } catch (SQLException ex) {
            // abaikan: pakai pilihan bawaan
        }
    }

    private void pesan(String s) {
        JOptionPane.showMessageDialog(this, s);
    }

    private boolean konfirmasi(String s) {
        return JOptionPane.showConfirmDialog(this, s, "Konfirmasi", JOptionPane.YES_NO_OPTION)
                == JOptionPane.YES_OPTION;
    }

    /** Parse angka >= 0; tampilkan pesan dan return null bila salah. */
    private Integer angka(JTextField f, String nama) {
        try {
            int v = Integer.parseInt(f.getText().trim());
            if (v < 0) {
                throw new NumberFormatException();
            }
            return v;
        } catch (NumberFormatException ex) {
            pesan(nama + " harus berupa angka bulat >= 0!");
            return null;
        }
    }

    private void baris(JPanel p, int row, String label, JComponent c) {
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(3, 5, 3, 5);
        g.anchor = GridBagConstraints.WEST;
        g.gridx = 0;
        g.gridy = row;
        p.add(new JLabel(label), g);
        g.gridx = 1;
        p.add(c, g);
    }

    private JPanel panelTombol(JButton... tombol) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        for (JButton b : tombol) {
            p.add(b);
        }
        return p;
    }

    private JPanel susunTab(JPanel form, JPanel tombol, JTable tabel) {
        JPanel kiri = new JPanel(new BorderLayout());
        kiri.add(form, BorderLayout.NORTH);
        kiri.add(tombol, BorderLayout.CENTER);
        JPanel root = new JPanel(new BorderLayout());
        root.add(kiri, BorderLayout.NORTH);
        root.add(new JScrollPane(tabel), BorderLayout.CENTER);
        return root;
    }

    // =====================================================================
    //  TAB 1 : RUTE / ARMADA  (Create, Read, Update, Delete item utama)
    // =====================================================================
    private JPanel buatTabRute() {
        cmbKelas.setEditable(true); // sesuaikan dengan isi kolom 'kelas' di database kamu
        JPanel form = new JPanel(new GridBagLayout());
        baris(form, 0, "Kota Asal", txtAsal);
        baris(form, 1, "Kota Tujuan", txtTujuan);
        baris(form, 2, "Nama Armada", txtArmada);
        baris(form, 3, "Kelas", cmbKelas);

        JButton tambah = new JButton("Tambah");
        JButton ubah = new JButton("Ubah");
        JButton hapus = new JButton("Hapus");
        JButton bersih = new JButton("Bersihkan");
        tambah.addActionListener(e -> tambahRute());
        ubah.addActionListener(e -> ubahRute());
        hapus.addActionListener(e -> hapusRute());
        bersih.addActionListener(e -> {
            tblRute.clearSelection();
            txtAsal.setText("");
            txtTujuan.setText("");
            txtArmada.setText("");
        });

        tblRute.getSelectionModel().addListSelectionListener(e -> {
            int r = tblRute.getSelectedRow();
            if (r >= 0 && !e.getValueIsAdjusting()) {
                txtAsal.setText(String.valueOf(mdlRute.getValueAt(r, 1)));
                txtTujuan.setText(String.valueOf(mdlRute.getValueAt(r, 2)));
                txtArmada.setText(String.valueOf(mdlRute.getValueAt(r, 3)));
                cmbKelas.setSelectedItem(String.valueOf(mdlRute.getValueAt(r, 4)));
            }
        });
        return susunTab(form, panelTombol(tambah, ubah, hapus, bersih), tblRute);
    }

    private void muatRute() {
        isiModel(mdlRute, "SELECT id_rute, asal, tujuan, nama_armada, kelas FROM rute ORDER BY id_rute");
    }

    private boolean rutePenuh() {
        if (txtAsal.getText().trim().isEmpty() || txtTujuan.getText().trim().isEmpty()
                || txtArmada.getText().trim().isEmpty()) {
            pesan("Asal, tujuan, dan nama armada wajib diisi!");
            return false;
        }
        return true;
    }

    private void tambahRute() {
        if (!rutePenuh()) {
            return;
        }
        if (eksekusi("INSERT INTO rute (asal, tujuan, nama_armada, kelas) VALUES (?, ?, ?, ?)",
                txtAsal.getText().trim(), txtTujuan.getText().trim(), txtArmada.getText().trim(),
                String.valueOf(cmbKelas.getSelectedItem()))) {
            pesan("Rute berhasil ditambahkan.");
            muatRute();
            muatComboRute();
        }
    }

    private void ubahRute() {
        int r = tblRute.getSelectedRow();
        if (r < 0) {
            pesan("Pilih rute di tabel dulu!");
            return;
        }
        if (!rutePenuh()) {
            return;
        }
        int id = Integer.parseInt(mdlRute.getValueAt(r, 0).toString());
        if (eksekusi("UPDATE rute SET asal=?, tujuan=?, nama_armada=?, kelas=? WHERE id_rute=?",
                txtAsal.getText().trim(), txtTujuan.getText().trim(), txtArmada.getText().trim(),
                String.valueOf(cmbKelas.getSelectedItem()), id)) {
            pesan("Rute berhasil diubah.");
            muatRute();
            muatComboRute();
            muatJadwal();
        }
    }

    private void hapusRute() {
        int r = tblRute.getSelectedRow();
        if (r < 0) {
            pesan("Pilih rute di tabel dulu!");
            return;
        }
        int id = Integer.parseInt(mdlRute.getValueAt(r, 0).toString());
        int jml = hitung("SELECT COUNT(*) FROM jadwal WHERE id_rute = ?", id);
        if (jml > 0) {
            pesan("Rute masih punya " + jml + " jadwal. Hapus jadwalnya dulu.");
            return;
        }
        if (konfirmasi("Hapus rute ID " + id + "?") && eksekusi("DELETE FROM rute WHERE id_rute = ?", id)) {
            pesan("Rute dihapus.");
            muatRute();
            muatComboRute();
        }
    }

    // =====================================================================
    //  TAB 2 : JADWAL  (slot waktu, harga dasar + tambahan, kapasitas kursi)
    // =====================================================================
    private JPanel buatTabJadwal() {
        cmbSesi.setEditable(true); // sesuaikan format sesi_waktu yang sudah ada di database
        txtTanggal.setToolTipText("Format: yyyy-MM-dd, contoh 2026-12-10");
        JPanel form = new JPanel(new GridBagLayout());
        baris(form, 0, "Rute / Armada", cmbRuteJadwal);
        baris(form, 1, "Tanggal (yyyy-MM-dd)", txtTanggal);
        baris(form, 2, "Sesi Waktu", cmbSesi);
        baris(form, 3, "Harga Dasar (Rp)", txtHargaDasar);
        baris(form, 4, "Biaya Tambahan (Rp)", txtBiayaTambahan);
        baris(form, 5, "Kapasitas Kursi", txtKapasitas);

        JButton tambah = new JButton("Tambah Jadwal");
        JButton ubahWaktu = new JButton("Ubah Waktu");
        JButton ubahHarga = new JButton("Ubah Harga");
        JButton ubahSemua = new JButton("Ubah Semua");
        JButton hapus = new JButton("Hapus Jadwal");
        JButton muat = new JButton("Refresh");
        tambah.addActionListener(e -> tambahJadwal());
        ubahWaktu.addActionListener(e -> ubahJadwal(true, false));
        ubahHarga.addActionListener(e -> ubahJadwal(false, true));
        ubahSemua.addActionListener(e -> ubahJadwal(true, true));
        hapus.addActionListener(e -> hapusJadwal());
        muat.addActionListener(e -> muatJadwal());

        tblJadwal.getSelectionModel().addListSelectionListener(e -> {
            int r = tblJadwal.getSelectedRow();
            if (r >= 0 && !e.getValueIsAdjusting()) {
                txtTanggal.setText(String.valueOf(mdlJadwal.getValueAt(r, 3)));
                cmbSesi.setSelectedItem(String.valueOf(mdlJadwal.getValueAt(r, 4)));
                txtHargaDasar.setText(String.valueOf(mdlJadwal.getValueAt(r, 5)));
                txtBiayaTambahan.setText(String.valueOf(mdlJadwal.getValueAt(r, 6)));
                txtKapasitas.setText(String.valueOf(mdlJadwal.getValueAt(r, 8)));
            }
        });
        return susunTab(form, panelTombol(tambah, ubahWaktu, ubahHarga, ubahSemua, hapus, muat), tblJadwal);
    }

    private void muatComboRute() {
        cmbRuteJadwal.removeAllItems();
        idRuteList.clear();
        try (Connection c = KoneksiDB.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT id_rute, asal, tujuan, nama_armada, kelas FROM rute ORDER BY id_rute");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                idRuteList.add(rs.getInt(1));
                cmbRuteJadwal.addItem(String.format("#%d %s - %s (%s, %s)", rs.getInt(1), rs.getString(2),
                        rs.getString(3), rs.getString(4), rs.getString(5)));
            }
        } catch (SQLException ex) {
            pesan("Gagal memuat daftar rute: " + ex.getMessage());
        }
    }

    private void muatJadwal() {
        isiModel(mdlJadwal,
                "SELECT j.id_jadwal, CONCAT(r.asal, ' - ', r.tujuan), r.nama_armada, j.tanggal, j.sesi_waktu, "
                + "j.harga_dasar, j.biaya_tambahan, (j.harga_dasar + j.biaya_tambahan), j.kapasitas, "
                + "(SELECT COUNT(*) FROM pemesanan p WHERE p.id_jadwal = j.id_jadwal AND p.status = 'Aktif') "
                + "FROM jadwal j JOIN rute r ON j.id_rute = r.id_rute ORDER BY j.tanggal, j.id_jadwal");
    }

    /** Validasi form jadwal. Return {harga, tambahan, kapasitas, tanggal(java.sql.Date)} atau null. */
    private Object[] bacaFormJadwal() {
        Integer harga = angka(txtHargaDasar, "Harga dasar");
        if (harga == null) {
            return null;
        }
        Integer tambahan = angka(txtBiayaTambahan, "Biaya tambahan");
        if (tambahan == null) {
            return null;
        }
        Integer kap = angka(txtKapasitas, "Kapasitas");
        if (kap == null) {
            return null;
        }
        if (kap == 0) {
            pesan("Kapasitas minimal 1 kursi!");
            return null;
        }
        java.sql.Date tgl;
        try {
            tgl = java.sql.Date.valueOf(LocalDate.parse(txtTanggal.getText().trim()));
        } catch (DateTimeParseException ex) {
            pesan("Tanggal harus berformat yyyy-MM-dd, contoh 2026-12-10");
            return null;
        }
        String sesi = String.valueOf(cmbSesi.getSelectedItem()).trim();
        if (sesi.isEmpty()) {
            pesan("Sesi waktu wajib diisi!");
            return null;
        }
        return new Object[]{harga, tambahan, kap, tgl, sesi};
    }

    private void tambahJadwal() {
        int idx = cmbRuteJadwal.getSelectedIndex();
        if (idx < 0) {
            pesan("Belum ada rute. Tambahkan rute dulu di tab Rute / Armada.");
            return;
        }
        Object[] f = bacaFormJadwal();
        if (f == null) {
            return;
        }
        if (eksekusi("INSERT INTO jadwal (id_rute, tanggal, sesi_waktu, harga_dasar, biaya_tambahan, kapasitas) "
                + "VALUES (?, ?, ?, ?, ?, ?)", idRuteList.get(idx), f[3], f[4], f[0], f[1], f[2])) {
            pesan("Jadwal berhasil ditambahkan.");
            muatJadwal();
        }
    }

    private void ubahJadwal(boolean waktu, boolean harga) {
        int r = tblJadwal.getSelectedRow();
        if (r < 0) {
            pesan("Pilih jadwal di tabel dulu!");
            return;
        }
        Object[] f = bacaFormJadwal();
        if (f == null) {
            return;
        }
        int id = Integer.parseInt(mdlJadwal.getValueAt(r, 0).toString());
        int terisi = hitung("SELECT COUNT(*) FROM pemesanan WHERE id_jadwal = ? AND status = 'Aktif'", id);
        if (terisi > (Integer) f[2]) {
            pesan("Kapasitas tidak boleh lebih kecil dari kursi yang sudah terisi (" + terisi + ")!");
            return;
        }
        boolean ok;
        if (waktu && harga) {
            ok = eksekusi("UPDATE jadwal SET id_rute=?, tanggal=?, sesi_waktu=?, harga_dasar=?, "
                    + "biaya_tambahan=?, kapasitas=? WHERE id_jadwal=?",
                    idRuteList.get(Math.max(0, cmbRuteJadwal.getSelectedIndex())), f[3], f[4], f[0], f[1], f[2], id);
        } else if (waktu) {
            ok = eksekusi("UPDATE jadwal SET tanggal=?, sesi_waktu=? WHERE id_jadwal=?", f[3], f[4], id);
        } else {
            ok = eksekusi("UPDATE jadwal SET harga_dasar=?, biaya_tambahan=?, kapasitas=? WHERE id_jadwal=?",
                    f[0], f[1], f[2], id);
        }
        if (ok) {
            pesan("Jadwal berhasil diubah.\nCatatan: pesanan lama tetap memakai total bayar saat dipesan.");
            muatJadwal();
        }
    }

    private void hapusJadwal() {
        int r = tblJadwal.getSelectedRow();
        if (r < 0) {
            pesan("Pilih jadwal di tabel dulu!");
            return;
        }
        int id = Integer.parseInt(mdlJadwal.getValueAt(r, 0).toString());
        int aktif = hitung("SELECT COUNT(*) FROM pemesanan WHERE id_jadwal = ? AND status = 'Aktif'", id);
        if (aktif > 0) {
            pesan("Jadwal masih punya " + aktif + " pesanan aktif, tidak bisa dihapus.");
            return;
        }
        if (konfirmasi("Hapus jadwal ID " + id + "?") && eksekusi("DELETE FROM jadwal WHERE id_jadwal = ?", id)) {
            pesan("Jadwal dihapus.");
            muatJadwal();
        }
    }

    // =====================================================================
    //  TAB 3 : REKAP & TRANSAKSI MEMBER  (Read)
    // =====================================================================
    private JPanel buatTabTransaksi() {
        JButton muat = new JButton("Refresh");
        muat.addActionListener(e -> {
            muatRekap();
            muatTransaksi();
        });
        cmbFilterStatus.addActionListener(e -> muatTransaksi());

        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        atas.add(new JLabel("Filter status transaksi:"));
        atas.add(cmbFilterStatus);
        atas.add(muat);
        atas.add(lblRingkasan);

        JPanel bawah = new JPanel(new BorderLayout());
        bawah.add(new JLabel("  Detail Transaksi"), BorderLayout.NORTH);
        bawah.add(new JScrollPane(tblTransaksi), BorderLayout.CENTER);
        JPanel tengah = new JPanel(new BorderLayout());
        tengah.add(new JLabel("  Rekap per Member"), BorderLayout.NORTH);
        tengah.add(new JScrollPane(tblRekap), BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, tengah, bawah);
        split.setResizeWeight(0.4);

        JPanel root = new JPanel(new BorderLayout());
        root.add(atas, BorderLayout.NORTH);
        root.add(split, BorderLayout.CENTER);
        return root;
    }

    private void muatRekap() {
        isiModel(mdlRekap,
                "SELECT u.id_user, u.username, u.nama_lengkap, "
                + "COALESCE(SUM(p.status = 'Aktif'), 0), COALESCE(SUM(p.status = 'Dibatalkan'), 0), "
                + "COALESCE(SUM(p.total_bayar), 0) "
                + "FROM users u LEFT JOIN pemesanan p ON p.id_user = u.id_user "
                + "WHERE u.role = 'member' GROUP BY u.id_user, u.username, u.nama_lengkap ORDER BY u.id_user");
    }

    private void muatTransaksi() {
        String filter = String.valueOf(cmbFilterStatus.getSelectedItem());
        String sql = "SELECT p.id_pesan, u.nama_lengkap, CONCAT(r.asal, ' - ', r.tujuan), j.tanggal, j.sesi_waktu, "
                + "p.nomor_kursi, p.total_bayar, p.status, p.waktu_pesan "
                + "FROM pemesanan p JOIN users u ON p.id_user = u.id_user "
                + "JOIN jadwal j ON p.id_jadwal = j.id_jadwal JOIN rute r ON j.id_rute = r.id_rute ";
        if ("Semua".equals(filter)) {
            isiModel(mdlTransaksi, sql + "ORDER BY p.id_pesan DESC");
        } else {
            isiModel(mdlTransaksi, sql + "WHERE p.status = ? ORDER BY p.id_pesan DESC", filter);
        }
        long total = 0;
        for (int i = 0; i < mdlTransaksi.getRowCount(); i++) {
            total += Long.parseLong(String.valueOf(mdlTransaksi.getValueAt(i, 6)));
        }
        lblRingkasan.setText("   Jumlah transaksi: " + mdlTransaksi.getRowCount()
                + "  |  Total pemasukan (no refund): Rp " + total);
    }

    // =====================================================================
    //  TAB 4 : KELOLA ADMIN  (Tambah admin, lihat, hapus admin lain)
    // =====================================================================
    private JPanel buatTabAdmin() {
        JPanel form = new JPanel(new GridBagLayout());
        baris(form, 0, "Username", txtAdmUser);
        baris(form, 1, "Password", txtAdmPass);
        baris(form, 2, "Nama Lengkap", txtAdmNama);
        baris(form, 3, "No HP", txtAdmHp);

        JButton tambah = new JButton("Tambah Admin");
        JButton hapus = new JButton("Hapus Admin Terpilih");
        tambah.addActionListener(e -> tambahAdmin());
        hapus.addActionListener(e -> hapusAdmin());
        return susunTab(form, panelTombol(tambah, hapus), tblAdmin);
    }

    private void muatAdmin() {
        isiModel(mdlAdmin, "SELECT id_user, username, nama_lengkap, no_hp FROM users WHERE role = 'admin' "
                + "ORDER BY id_user");
    }

    private void tambahAdmin() {
        String user = txtAdmUser.getText().trim();
        String pass = new String(txtAdmPass.getPassword());
        String nama = txtAdmNama.getText().trim();
        String hp = txtAdmHp.getText().trim();
        if (user.isEmpty() || pass.isEmpty() || nama.isEmpty() || hp.isEmpty()) {
            pesan("Semua kolom admin baru wajib diisi!");
            return;
        }
        if (eksekusi("INSERT INTO users (username, password, nama_lengkap, no_hp, role) "
                + "VALUES (?, ?, ?, ?, 'admin')", user, pass, nama, hp)) {
            pesan("Admin baru ditambahkan.");
            txtAdmUser.setText("");
            txtAdmPass.setText("");
            txtAdmNama.setText("");
            txtAdmHp.setText("");
            muatAdmin();
        }
    }

    private void hapusAdmin() {
        int r = tblAdmin.getSelectedRow();
        if (r < 0) {
            pesan("Pilih admin di tabel dulu!");
            return;
        }
        int id = Integer.parseInt(mdlAdmin.getValueAt(r, 0).toString());
        if (id == idAdmin) {
            pesan("Kamu tidak bisa menghapus akunmu sendiri yang sedang login!");
            return;
        }
        if (konfirmasi("Hapus admin '" + mdlAdmin.getValueAt(r, 1) + "'?")
                && eksekusi("DELETE FROM users WHERE id_user = ? AND role = 'admin'", id)) {
            pesan("Admin dihapus.");
            muatAdmin();
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new AdminForm().setVisible(true));
    }
}