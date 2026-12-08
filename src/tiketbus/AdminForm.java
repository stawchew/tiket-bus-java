/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package tiketbus;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author keysharmnt
 */
public class AdminForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminForm.class.getName());

    private int idAdmin;

    /**
     * Creates new form AdminForm
     */
    public AdminForm() {
        initComponents();
    }

    public AdminForm(int idAdmin, String namaAdmin) {
        this();
        this.idAdmin = idAdmin;
        setTitle("Dashboard Admin - " + namaAdmin);
        setLocationRelativeTo(null);
        muatRute();
        muatComboRute();
        muatJadwal();
        muatTransaksi();
        muatAdmin();
    }

    // Mengisi JTable dengan hasil query. Jumlah kolom query harus sama dengan kolom tabel di Design.
    private void isiTabel(JTable tabel, String sql) {
        DefaultTableModel model = (DefaultTableModel) tabel.getModel();
        model.setRowCount(0);
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int jumlahKolom = model.getColumnCount();
            while (rs.next()) {
                Object[] baris = new Object[jumlahKolom];
                for (int i = 0; i < jumlahKolom; i++) {
                    baris[i] = rs.getObject(i + 1);
                }
                model.addRow(baris);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + ex.getMessage());
        }
    }

    private void muatRute() {
        isiTabel(tblRute, "SELECT id_rute, asal, tujuan, nama_armada, kelas FROM rute ORDER BY id_rute");
    }

    private void muatComboRute() {
        cmbRuteJadwal.removeAllItems();
        String sql = "SELECT id_rute, asal, tujuan, nama_armada, kelas FROM rute ORDER BY id_rute";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                cmbRuteJadwal.addItem(rs.getInt("id_rute") + " - " + rs.getString("asal") + " - "
                        + rs.getString("tujuan") + " (" + rs.getString("nama_armada") + ", " + rs.getString("kelas") + ")");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat daftar rute: " + ex.getMessage());
        }
    }

    private void muatJadwal() {
        isiTabel(tblJadwal, "SELECT j.id_jadwal, CONCAT(r.asal, ' - ', r.tujuan), r.nama_armada, j.tanggal, "
                + "j.sesi_waktu, j.harga_dasar, j.biaya_tambahan, (j.harga_dasar + j.biaya_tambahan), j.kapasitas "
                + "FROM jadwal j JOIN rute r ON j.id_rute = r.id_rute ORDER BY j.tanggal, j.id_jadwal");
    }

    private void muatTransaksi() {
        isiTabel(tblTransaksi, "SELECT p.id_pesan, u.nama_lengkap, CONCAT(r.asal, ' - ', r.tujuan), j.tanggal, "
                + "j.sesi_waktu, p.nomor_kursi, p.total_bayar, p.status, p.waktu_pesan "
                + "FROM pemesanan p JOIN users u ON p.id_user = u.id_user "
                + "JOIN jadwal j ON p.id_jadwal = j.id_jadwal JOIN rute r ON j.id_rute = r.id_rute "
                + "ORDER BY p.id_pesan DESC");
        int total = 0;
        for (int i = 0; i < tblTransaksi.getRowCount(); i++) {
            total += Integer.parseInt(tblTransaksi.getValueAt(i, 6).toString());
        }
        lblRingkasan.setText("   Jumlah transaksi: " + tblTransaksi.getRowCount() + "  |  Total pemasukan: Rp " + total);
    }

    private void muatAdmin() {
        isiTabel(tblAdmin, "SELECT id_user, username, nama_lengkap, no_hp FROM users WHERE role = 'admin' ORDER BY id_user");
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        panelRute = new javax.swing.JPanel();
        lblAsal = new javax.swing.JLabel();
        txtAsal = new javax.swing.JTextField();
        lblTujuan = new javax.swing.JLabel();
        txtTujuan = new javax.swing.JTextField();
        lblArmada = new javax.swing.JLabel();
        txtArmada = new javax.swing.JTextField();
        lblKelas = new javax.swing.JLabel();
        cmbKelas = new javax.swing.JComboBox<>();
        btnTambahRute = new javax.swing.JButton();
        btnUbahRute = new javax.swing.JButton();
        btnHapusRute = new javax.swing.JButton();
        scrollRute = new javax.swing.JScrollPane();
        tblRute = new javax.swing.JTable();
        panelJadwal = new javax.swing.JPanel();
        lblRuteJadwal = new javax.swing.JLabel();
        cmbRuteJadwal = new javax.swing.JComboBox<>();
        lblTanggal = new javax.swing.JLabel();
        txtTanggal = new javax.swing.JTextField();
        lblSesi = new javax.swing.JLabel();
        cmbSesi = new javax.swing.JComboBox<>();
        lblHargaDasar = new javax.swing.JLabel();
        txtHargaDasar = new javax.swing.JTextField();
        lblBiayaTambahan = new javax.swing.JLabel();
        txtBiayaTambahan = new javax.swing.JTextField();
        lblKapasitas = new javax.swing.JLabel();
        txtKapasitas = new javax.swing.JTextField();
        btnTambahJadwal = new javax.swing.JButton();
        btnUbahJadwal = new javax.swing.JButton();
        btnHapusJadwal = new javax.swing.JButton();
        scrollJadwal = new javax.swing.JScrollPane();
        tblJadwal = new javax.swing.JTable();
        panelTransaksi = new javax.swing.JPanel();
        btnRefreshTransaksi = new javax.swing.JButton();
        lblRingkasan = new javax.swing.JLabel();
        scrollTransaksi = new javax.swing.JScrollPane();
        tblTransaksi = new javax.swing.JTable();
        panelAdmin = new javax.swing.JPanel();
        btnHapusAdmin = new javax.swing.JButton();
        scrollAdmin = new javax.swing.JScrollPane();
        tblAdmin = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblAsal.setText("Kota Asal");

        lblTujuan.setText("Kota Tujuan");

        lblArmada.setText("Nama Armada");

        lblKelas.setText("Kelas");

        cmbKelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ekonomi", "Bisnis", "Eksekutif" }));

        btnTambahRute.setText("Tambah");
        btnTambahRute.addActionListener(this::btnTambahRuteActionPerformed);

        btnUbahRute.setText("Ubah");
        btnUbahRute.addActionListener(this::btnUbahRuteActionPerformed);

        btnHapusRute.setText("Hapus");
        btnHapusRute.addActionListener(this::btnHapusRuteActionPerformed);

        tblRute.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Asal", "Tujuan", "Armada", "Kelas"
            }
        ));
        tblRute.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblRuteMouseClicked(evt);
            }
        });
        scrollRute.setViewportView(tblRute);

        javax.swing.GroupLayout panelRuteLayout = new javax.swing.GroupLayout(panelRute);
        panelRute.setLayout(panelRuteLayout);
        panelRuteLayout.setHorizontalGroup(
            panelRuteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollRute, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(panelRuteLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelRuteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRuteLayout.createSequentialGroup()
                        .addComponent(lblAsal, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtAsal, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelRuteLayout.createSequentialGroup()
                        .addComponent(lblTujuan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtTujuan, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelRuteLayout.createSequentialGroup()
                        .addComponent(lblArmada, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtArmada, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelRuteLayout.createSequentialGroup()
                        .addComponent(lblKelas, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cmbKelas, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelRuteLayout.createSequentialGroup()
                        .addComponent(btnTambahRute)
                        .addGap(10, 10, 10)
                        .addComponent(btnUbahRute)
                        .addGap(10, 10, 10)
                        .addComponent(btnHapusRute)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panelRuteLayout.setVerticalGroup(
            panelRuteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRuteLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelRuteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAsal)
                    .addComponent(txtAsal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelRuteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTujuan)
                    .addComponent(txtTujuan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelRuteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblArmada)
                    .addComponent(txtArmada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelRuteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKelas)
                    .addComponent(cmbKelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelRuteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambahRute)
                    .addComponent(btnUbahRute)
                    .addComponent(btnHapusRute))
                .addGap(8, 8, 8)
                .addComponent(scrollRute, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Rute / Armada", panelRute);

        lblRuteJadwal.setText("Rute / Armada");

        cmbRuteJadwal.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Rute 1" }));

        lblTanggal.setText("Tanggal (yyyy-MM-dd)");

        lblSesi.setText("Sesi Waktu");

        cmbSesi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pagi", "Siang", "Malam" }));

        lblHargaDasar.setText("Harga Dasar (Rp)");

        lblBiayaTambahan.setText("Biaya Tambahan (Rp)");

        lblKapasitas.setText("Kapasitas Kursi");

        btnTambahJadwal.setText("Tambah");
        btnTambahJadwal.addActionListener(this::btnTambahJadwalActionPerformed);

        btnUbahJadwal.setText("Ubah");
        btnUbahJadwal.addActionListener(this::btnUbahJadwalActionPerformed);

        btnHapusJadwal.setText("Hapus");
        btnHapusJadwal.addActionListener(this::btnHapusJadwalActionPerformed);

        tblJadwal.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Jadwal", "Rute", "Armada", "Tanggal", "Sesi", "Harga Dasar", "Biaya Tambahan", "Total Tarif", "Kapasitas"
            }
        ));
        tblJadwal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblJadwalMouseClicked(evt);
            }
        });
        scrollJadwal.setViewportView(tblJadwal);

        javax.swing.GroupLayout panelJadwalLayout = new javax.swing.GroupLayout(panelJadwal);
        panelJadwal.setLayout(panelJadwalLayout);
        panelJadwalLayout.setHorizontalGroup(
            panelJadwalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollJadwal, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(panelJadwalLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelJadwalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelJadwalLayout.createSequentialGroup()
                        .addComponent(lblRuteJadwal, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cmbRuteJadwal, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelJadwalLayout.createSequentialGroup()
                        .addComponent(lblTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelJadwalLayout.createSequentialGroup()
                        .addComponent(lblSesi, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(cmbSesi, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelJadwalLayout.createSequentialGroup()
                        .addComponent(lblHargaDasar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtHargaDasar, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelJadwalLayout.createSequentialGroup()
                        .addComponent(lblBiayaTambahan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtBiayaTambahan, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelJadwalLayout.createSequentialGroup()
                        .addComponent(lblKapasitas, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(txtKapasitas, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelJadwalLayout.createSequentialGroup()
                        .addComponent(btnTambahJadwal)
                        .addGap(10, 10, 10)
                        .addComponent(btnUbahJadwal)
                        .addGap(10, 10, 10)
                        .addComponent(btnHapusJadwal)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panelJadwalLayout.setVerticalGroup(
            panelJadwalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelJadwalLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelJadwalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRuteJadwal)
                    .addComponent(cmbRuteJadwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelJadwalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTanggal)
                    .addComponent(txtTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelJadwalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSesi)
                    .addComponent(cmbSesi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelJadwalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHargaDasar)
                    .addComponent(txtHargaDasar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelJadwalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBiayaTambahan)
                    .addComponent(txtBiayaTambahan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelJadwalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKapasitas)
                    .addComponent(txtKapasitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(panelJadwalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambahJadwal)
                    .addComponent(btnUbahJadwal)
                    .addComponent(btnHapusJadwal))
                .addGap(8, 8, 8)
                .addComponent(scrollJadwal, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Jadwal, Waktu & Harga", panelJadwal);

        btnRefreshTransaksi.setText("Refresh");
        btnRefreshTransaksi.addActionListener(this::btnRefreshTransaksiActionPerformed);

        lblRingkasan.setText(" ");

        tblTransaksi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID Pesan", "Member", "Rute", "Tanggal", "Sesi", "Kursi", "Total Bayar", "Status", "Waktu Pesan"
            }
        ));
        scrollTransaksi.setViewportView(tblTransaksi);

        javax.swing.GroupLayout panelTransaksiLayout = new javax.swing.GroupLayout(panelTransaksi);
        panelTransaksi.setLayout(panelTransaksiLayout);
        panelTransaksiLayout.setHorizontalGroup(
            panelTransaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollTransaksi, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(panelTransaksiLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnRefreshTransaksi)
                .addGap(10, 10, 10)
                .addComponent(lblRingkasan)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panelTransaksiLayout.setVerticalGroup(
            panelTransaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTransaksiLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelTransaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRefreshTransaksi)
                    .addComponent(lblRingkasan))
                .addGap(8, 8, 8)
                .addComponent(scrollTransaksi, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Rekap & Transaksi Member", panelTransaksi);

        btnHapusAdmin.setText("Hapus Admin Terpilih");
        btnHapusAdmin.addActionListener(this::btnHapusAdminActionPerformed);

        tblAdmin.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Username", "Nama Lengkap", "No HP"
            }
        ));
        scrollAdmin.setViewportView(tblAdmin);

        javax.swing.GroupLayout panelAdminLayout = new javax.swing.GroupLayout(panelAdmin);
        panelAdmin.setLayout(panelAdminLayout);
        panelAdminLayout.setHorizontalGroup(
            panelAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollAdmin, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(panelAdminLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnHapusAdmin)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        panelAdminLayout.setVerticalGroup(
            panelAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAdminLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnHapusAdmin)
                .addGap(8, 8, 8)
                .addComponent(scrollAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Kelola Admin", panelAdmin);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 940, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 640, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahRuteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahRuteActionPerformed

        String asal = txtAsal.getText().trim();
        String tujuan = txtTujuan.getText().trim();
        String armada = txtArmada.getText().trim();
        String kelas = cmbKelas.getSelectedItem().toString();

        if (asal.isEmpty() || tujuan.isEmpty() || armada.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom wajib diisi!");
            return;
        }

        String sql = "INSERT INTO rute (asal, tujuan, nama_armada, kelas) VALUES (?, ?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, asal);
            ps.setString(2, tujuan);
            ps.setString(3, armada);
            ps.setString(4, kelas);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Rute berhasil ditambahkan!");
            muatRute();
            muatComboRute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menambah rute: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnTambahRuteActionPerformed

    private void btnUbahRuteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahRuteActionPerformed

        int baris = tblRute.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih rute di tabel dulu!");
            return;
        }
        int id = Integer.parseInt(tblRute.getValueAt(baris, 0).toString());
        String asal = txtAsal.getText().trim();
        String tujuan = txtTujuan.getText().trim();
        String armada = txtArmada.getText().trim();
        String kelas = cmbKelas.getSelectedItem().toString();

        if (asal.isEmpty() || tujuan.isEmpty() || armada.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom wajib diisi!");
            return;
        }

        String sql = "UPDATE rute SET asal = ?, tujuan = ?, nama_armada = ?, kelas = ? WHERE id_rute = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, asal);
            ps.setString(2, tujuan);
            ps.setString(3, armada);
            ps.setString(4, kelas);
            ps.setInt(5, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Rute berhasil diubah!");
            muatRute();
            muatComboRute();
            muatJadwal();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah rute: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnUbahRuteActionPerformed

    private void btnHapusRuteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusRuteActionPerformed

        int baris = tblRute.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih rute di tabel dulu!");
            return;
        }
        int id = Integer.parseInt(tblRute.getValueAt(baris, 0).toString());
        int ok = JOptionPane.showConfirmDialog(this, "Hapus rute ID " + id + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM rute WHERE id_rute = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Rute dihapus!");
            muatRute();
            muatComboRute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus (mungkin rute masih dipakai jadwal): " + ex.getMessage());
        }
    }//GEN-LAST:event_btnHapusRuteActionPerformed

    private void tblRuteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblRuteMouseClicked

        int baris = tblRute.getSelectedRow();
        txtAsal.setText(tblRute.getValueAt(baris, 1).toString());
        txtTujuan.setText(tblRute.getValueAt(baris, 2).toString());
        txtArmada.setText(tblRute.getValueAt(baris, 3).toString());
        cmbKelas.setSelectedItem(tblRute.getValueAt(baris, 4).toString());
    }//GEN-LAST:event_tblRuteMouseClicked

    private void btnTambahJadwalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahJadwalActionPerformed

        if (cmbRuteJadwal.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Belum ada rute. Tambahkan rute dulu!");
            return;
        }
        // item combo berbentuk "1 - Jakarta - Bandung ...", ambil angka sebelum " - " sebagai id rute
        int idRute = Integer.parseInt(cmbRuteJadwal.getSelectedItem().toString().split(" - ")[0]);
        String tanggal = txtTanggal.getText().trim();
        String sesi = cmbSesi.getSelectedItem().toString();

        int hargaDasar;
        int biayaTambahan;
        int kapasitas;
        try {
            hargaDasar = Integer.parseInt(txtHargaDasar.getText().trim());
            biayaTambahan = Integer.parseInt(txtBiayaTambahan.getText().trim());
            kapasitas = Integer.parseInt(txtKapasitas.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga, biaya tambahan, dan kapasitas harus berupa angka!");
            return;
        }
        if (tanggal.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tanggal wajib diisi (yyyy-MM-dd)!");
            return;
        }

        String sql = "INSERT INTO jadwal (id_rute, tanggal, sesi_waktu, harga_dasar, biaya_tambahan, kapasitas) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idRute);
            ps.setString(2, tanggal);
            ps.setString(3, sesi);
            ps.setInt(4, hargaDasar);
            ps.setInt(5, biayaTambahan);
            ps.setInt(6, kapasitas);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Jadwal berhasil ditambahkan!");
            muatJadwal();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menambah jadwal: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnTambahJadwalActionPerformed

    private void btnUbahJadwalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahJadwalActionPerformed

        int baris = tblJadwal.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih jadwal di tabel dulu!");
            return;
        }
        int idJadwal = Integer.parseInt(tblJadwal.getValueAt(baris, 0).toString());
        int idRute = Integer.parseInt(cmbRuteJadwal.getSelectedItem().toString().split(" - ")[0]);
        String tanggal = txtTanggal.getText().trim();
        String sesi = cmbSesi.getSelectedItem().toString();

        int hargaDasar;
        int biayaTambahan;
        int kapasitas;
        try {
            hargaDasar = Integer.parseInt(txtHargaDasar.getText().trim());
            biayaTambahan = Integer.parseInt(txtBiayaTambahan.getText().trim());
            kapasitas = Integer.parseInt(txtKapasitas.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga, biaya tambahan, dan kapasitas harus berupa angka!");
            return;
        }

        String sql = "UPDATE jadwal SET id_rute = ?, tanggal = ?, sesi_waktu = ?, harga_dasar = ?, "
                + "biaya_tambahan = ?, kapasitas = ? WHERE id_jadwal = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idRute);
            ps.setString(2, tanggal);
            ps.setString(3, sesi);
            ps.setInt(4, hargaDasar);
            ps.setInt(5, biayaTambahan);
            ps.setInt(6, kapasitas);
            ps.setInt(7, idJadwal);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Jadwal berhasil diubah!");
            muatJadwal();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah jadwal: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnUbahJadwalActionPerformed

    private void btnHapusJadwalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusJadwalActionPerformed

        int baris = tblJadwal.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih jadwal di tabel dulu!");
            return;
        }
        int idJadwal = Integer.parseInt(tblJadwal.getValueAt(baris, 0).toString());
        int ok = JOptionPane.showConfirmDialog(this, "Hapus jadwal ID " + idJadwal + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM jadwal WHERE id_jadwal = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idJadwal);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Jadwal dihapus!");
            muatJadwal();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus (mungkin sudah ada pesanan): " + ex.getMessage());
        }
    }//GEN-LAST:event_btnHapusJadwalActionPerformed

    private void tblJadwalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblJadwalMouseClicked

        int baris = tblJadwal.getSelectedRow();
        txtTanggal.setText(tblJadwal.getValueAt(baris, 3).toString());
        cmbSesi.setSelectedItem(tblJadwal.getValueAt(baris, 4).toString());
        txtHargaDasar.setText(tblJadwal.getValueAt(baris, 5).toString());
        txtBiayaTambahan.setText(tblJadwal.getValueAt(baris, 6).toString());
        txtKapasitas.setText(tblJadwal.getValueAt(baris, 8).toString());
    }//GEN-LAST:event_tblJadwalMouseClicked

    private void btnRefreshTransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshTransaksiActionPerformed

        muatTransaksi();
    }//GEN-LAST:event_btnRefreshTransaksiActionPerformed

    private void btnHapusAdminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusAdminActionPerformed

        int baris = tblAdmin.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih admin di tabel dulu!");
            return;
        }
        int id = Integer.parseInt(tblAdmin.getValueAt(baris, 0).toString());
        if (id == idAdmin) {
            JOptionPane.showMessageDialog(this, "Kamu tidak bisa menghapus akunmu sendiri!");
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this, "Hapus admin ini?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM users WHERE id_user = ? AND role = 'admin'";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Admin dihapus!");
            muatAdmin();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus admin: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnHapusAdminActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new AdminForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapusAdmin;
    private javax.swing.JButton btnHapusJadwal;
    private javax.swing.JButton btnHapusRute;
    private javax.swing.JButton btnRefreshTransaksi;
    private javax.swing.JButton btnTambahJadwal;
    private javax.swing.JButton btnTambahRute;
    private javax.swing.JButton btnUbahJadwal;
    private javax.swing.JButton btnUbahRute;
    private javax.swing.JComboBox<String> cmbKelas;
    private javax.swing.JComboBox<String> cmbRuteJadwal;
    private javax.swing.JComboBox<String> cmbSesi;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblArmada;
    private javax.swing.JLabel lblAsal;
    private javax.swing.JLabel lblBiayaTambahan;
    private javax.swing.JLabel lblHargaDasar;
    private javax.swing.JLabel lblKapasitas;
    private javax.swing.JLabel lblKelas;
    private javax.swing.JLabel lblRingkasan;
    private javax.swing.JLabel lblRuteJadwal;
    private javax.swing.JLabel lblSesi;
    private javax.swing.JLabel lblTanggal;
    private javax.swing.JLabel lblTujuan;
    private javax.swing.JPanel panelAdmin;
    private javax.swing.JPanel panelJadwal;
    private javax.swing.JPanel panelRute;
    private javax.swing.JPanel panelTransaksi;
    private javax.swing.JScrollPane scrollAdmin;
    private javax.swing.JScrollPane scrollJadwal;
    private javax.swing.JScrollPane scrollRute;
    private javax.swing.JScrollPane scrollTransaksi;
    private javax.swing.JTable tblAdmin;
    private javax.swing.JTable tblJadwal;
    private javax.swing.JTable tblRute;
    private javax.swing.JTable tblTransaksi;
    private javax.swing.JTextField txtArmada;
    private javax.swing.JTextField txtAsal;
    private javax.swing.JTextField txtBiayaTambahan;
    private javax.swing.JTextField txtHargaDasar;
    private javax.swing.JTextField txtKapasitas;
    private javax.swing.JTextField txtTanggal;
    private javax.swing.JTextField txtTujuan;
    // End of variables declaration//GEN-END:variables
}
