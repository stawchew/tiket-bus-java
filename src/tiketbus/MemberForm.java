/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package tiketbus;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author keysharmnt
 */
public class MemberForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MemberForm.class.getName());

    /**
     * Creates new form MemberForm
     */
    public MemberForm() {
        initComponents();
        txtPassLama.setEchoChar('*');
        txtPassBaru.setEchoChar('*');
        txtKonfirmasiPass.setEchoChar('*');
    }
    
    private int idMember;
    private String namaMember;
    private final java.util.List<JadwalItem> daftarJadwal = new java.util.ArrayList<>();
    private boolean sedangMuat = false;

    private static class JadwalItem {
    int id;
    int kapasitas;
    int harga;
    }

    public MemberForm(int idMember, String namaMember) {
        this();
        this.idMember = idMember;
        this.namaMember = namaMember;
        setTitle("Dashboard Member - " + namaMember);
        javax.swing.JMenuBar menuBar = new javax.swing.JMenuBar();
        javax.swing.JMenu menuAkun = new javax.swing.JMenu("Akun");
        javax.swing.JMenuItem itemLogout = new javax.swing.JMenuItem("Logout");
        itemLogout.addActionListener(e -> {
        new LoginForm().setVisible(true);
        dispose();
        });
        menuAkun.add(itemLogout);
        menuBar.add(menuAkun);
        setJMenuBar(menuBar);
        pack();
        setLocationRelativeTo(null);
        muatJadwal();
        muatJadwalBaru();
        muatPesanan();
        muatProfil();
    }
    

    private void muatJadwal() {
        sedangMuat = true;
        cmbJadwal.removeAllItems();
        daftarJadwal.clear();

        String sql = "SELECT j.id_jadwal, r.asal, r.tujuan, r.nama_armada, r.kelas, j.tanggal, "
            + "j.sesi_waktu, j.harga_dasar, j.biaya_tambahan, j.kapasitas "
            + "FROM jadwal j JOIN rute r ON j.id_rute = r.id_rute "
            + "ORDER BY j.tanggal, j.id_jadwal";
        try (Connection conn = KoneksiDB.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            JadwalItem it = new JadwalItem();
            it.id = rs.getInt("id_jadwal");
            it.kapasitas = rs.getInt("kapasitas");
            it.harga = rs.getInt("harga_dasar") + rs.getInt("biaya_tambahan");
            daftarJadwal.add(it);

            cmbJadwal.addItem(String.format("#%d | %s - %s (%s, %s) | %s %s | Rp %d",
                    it.id, rs.getString("asal"), rs.getString("tujuan"),
                    rs.getString("nama_armada"), rs.getString("kelas"),
                    rs.getString("tanggal"), rs.getString("sesi_waktu"), it.harga));
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Gagal memuat jadwal: " + ex.getMessage());
    }
    sedangMuat = false;
    muatKursi();
}

private void muatKursi() {
    DefaultTableModel model = new DefaultTableModel(new String[]{"Nomor Kursi", "Status"}, 0);
    tblKursi.setModel(model);
    cmbKursi.removeAllItems();

    int idx = cmbJadwal.getSelectedIndex();
    if (idx < 0 || idx >= daftarJadwal.size()) {
        lblInfo.setText("Belum ada jadwal tersedia.");
        return;
    }
    JadwalItem it = daftarJadwal.get(idx);

    Set<String> terisi = new HashSet<>();
    String sql = "SELECT nomor_kursi FROM pemesanan WHERE id_jadwal = ? AND status = 'Aktif'";
    try (Connection conn = KoneksiDB.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, it.id);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                terisi.add(rs.getString("nomor_kursi"));
            }
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Gagal cek kursi: " + ex.getMessage());
        return;
    }

    String[] huruf = {"A", "B", "C", "D"};
    int jumlah = 0;
    int kosong = 0;
    int baris = 1;
    while (jumlah < it.kapasitas) {
        for (String h : huruf) {
            if (jumlah >= it.kapasitas) break;
            String kursi = baris + h;
            boolean isi = terisi.contains(kursi);
            model.addRow(new Object[]{kursi, isi ? "TERISI" : "KOSONG"});
            if (!isi) {
                cmbKursi.addItem(kursi);
                kosong++;
            }
            jumlah++;
        }
        baris++;
    }
    lblInfo.setText("Kapasitas: " + it.kapasitas + " | Kosong: " + kosong + " | Tarif: Rp " + it.harga);
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cmbJadwal = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        lblInfo = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        cmbKursi = new javax.swing.JComboBox<>();
        btnPesan = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKursi = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblPesanan = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        cmbJadwalBaru = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        cmbKursiBaru = new javax.swing.JComboBox<>();
        btnReschedule = new javax.swing.JButton();
        btnBatalPesan = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtNamaProfil = new javax.swing.JTextField();
        txtHpProfil = new javax.swing.JTextField();
        lblUsernameProfil = new javax.swing.JLabel();
        btnSimpanProfil = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        btnGantiPass = new javax.swing.JButton();
        btnBatalProfil = new javax.swing.JButton();
        txtPassLama = new javax.swing.JPasswordField();
        txtPassBaru = new javax.swing.JPasswordField();
        txtKonfirmasiPass = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Pilih Jadwal : ");

        cmbJadwal.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbJadwal.addActionListener(this::cmbJadwalActionPerformed);

        jLabel2.setText("Info kapasitas dan tarif :");

        jLabel4.setText("Pilihan kursi kosong : ");

        cmbKursi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnPesan.setText("Pesan Tiket");
        btnPesan.addActionListener(this::btnPesanActionPerformed);

        tblKursi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblKursi);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(lblInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbJadwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnPesan)
                            .addComponent(cmbKursi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(150, Short.MAX_VALUE))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cmbJadwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(lblInfo))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cmbKursi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnPesan)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Pesan Tiket", jPanel1);

        tblPesanan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblPesanan);

        jLabel3.setText("Ubah jadwal ke :");

        cmbJadwalBaru.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilihan jadwal baru" }));
        cmbJadwalBaru.addActionListener(this::cmbJadwalBaruActionPerformed);

        jLabel5.setText("Kursi baru :");

        cmbKursiBaru.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilihan kursi baru" }));

        btnReschedule.setText("Update Jadwal");
        btnReschedule.addActionListener(this::btnRescheduleActionPerformed);

        btnBatalPesan.setText("Batalkan Pesanan");
        btnBatalPesan.addActionListener(this::btnBatalPesanActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 608, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbJadwalBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbKursiBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnReschedule)
                        .addGap(18, 18, 18)
                        .addComponent(btnBatalPesan)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 417, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cmbJadwalBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cmbKursiBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnReschedule)
                    .addComponent(btnBatalPesan))
                .addGap(18, 18, 18))
        );

        jTabbedPane1.addTab("Pesanan Saya", jPanel2);

        jLabel6.setText("Username :");

        jLabel7.setText("Nama Lengkap :");

        jLabel8.setText("No HP :");

        btnSimpanProfil.setText("Simpan");
        btnSimpanProfil.addActionListener(this::btnSimpanProfilActionPerformed);

        jLabel10.setText("Password Lama :");

        jLabel11.setText("Password Baru :");

        jLabel12.setText("Konfirmasi Password Baru :");

        btnGantiPass.setText("Ganti Password");
        btnGantiPass.addActionListener(this::btnGantiPassActionPerformed);

        btnBatalProfil.setText("Batal");
        btnBatalProfil.addActionListener(this::btnBatalProfilActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnBatalProfil)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSimpanProfil))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnGantiPass))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 523, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel11)
                                    .addComponent(jLabel12))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(txtPassLama, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtPassBaru, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtKonfirmasiPass, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 353, Short.MAX_VALUE)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel8))
                                .addGap(89, 89, 89)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtHpProfil)
                                    .addComponent(txtNamaProfil)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(lblUsernameProfil)
                                        .addGap(0, 0, Short.MAX_VALUE)))))))
                .addGap(44, 44, 44))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(lblUsernameProfil))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtNamaProfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtHpProfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpanProfil)
                    .addComponent(btnBatalProfil))
                .addGap(37, 37, 37)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtPassLama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtPassBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txtKonfirmasiPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnGantiPass)
                .addContainerGap(182, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Profil", jPanel3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 603, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 58, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPesanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesanActionPerformed
        int idx = cmbJadwal.getSelectedIndex();
    Object kursiObj = cmbKursi.getSelectedItem();
    if (idx < 0 || kursiObj == null) {
        JOptionPane.showMessageDialog(this, "Tidak ada kursi kosong pada jadwal ini!");
        return;
    }
    JadwalItem it = daftarJadwal.get(idx);
    String kursi = kursiObj.toString();

    String cekSql = "SELECT COUNT(*) FROM pemesanan WHERE id_jadwal = ? AND nomor_kursi = ? AND status = 'Aktif'";
    String insSql = "INSERT INTO pemesanan (id_user, id_jadwal, nomor_kursi, total_bayar, status) VALUES (?, ?, ?, ?, 'Aktif')";

    try (Connection conn = KoneksiDB.getConnection()) {
        try (PreparedStatement ps = conn.prepareStatement(cekSql)) {
            ps.setInt(1, it.id);
            ps.setString(2, kursi);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    JOptionPane.showMessageDialog(this, "Kursi " + kursi + " baru saja terisi!");
                    muatKursi();
                    return;
                }
            }
        }
        try (PreparedStatement ps = conn.prepareStatement(insSql)) {
            ps.setInt(1, idMember);
            ps.setInt(2, it.id);
            ps.setString(3, kursi);
            ps.setInt(4, it.harga);
            ps.executeUpdate();
        }
        JOptionPane.showMessageDialog(this, "Tiket berhasil dipesan! Kursi: " + kursi + " | Total: Rp " + it.harga);
        muatKursi();
        muatPesanan();
        muatKursiBaru();
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Gagal memesan tiket: " + ex.getMessage());
    }
    }//GEN-LAST:event_btnPesanActionPerformed

    private void cmbJadwalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbJadwalActionPerformed
        if (!sedangMuat) {
            muatKursi();
        }
    }//GEN-LAST:event_cmbJadwalActionPerformed

    private void cmbJadwalBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbJadwalBaruActionPerformed
        if (!sedangMuat) {
            muatKursiBaru();
        }
    }//GEN-LAST:event_cmbJadwalBaruActionPerformed

    private void btnBatalPesanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalPesanActionPerformed
        int row = tblPesanan.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih pesanan yang ingin dibatalkan!");
            return;
        }
        int idPesan = Integer.parseInt(tblPesanan.getValueAt(row, 0).toString());
        if (!"Aktif".equals(tblPesanan.getValueAt(row, 7).toString())) {
            JOptionPane.showMessageDialog(this, "Pesanan ini sudah dibatalkan.");
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this,
                "Batalkan pesanan ID " + idPesan + "?\nKetentuan NO REFUND berlaku.",
                "Konfirmasi Pembatalan", JOptionPane.YES_NO_OPTION);
        if (ok != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "UPDATE pemesanan SET status = 'Dibatalkan' WHERE id_pesan = ? AND id_user = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPesan);
            ps.setInt(2, idMember);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Pesanan dibatalkan (No Refund).");
            muatPesanan();
            muatKursi();
            muatKursiBaru();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal membatalkan: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnBatalPesanActionPerformed

    private void btnRescheduleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRescheduleActionPerformed
        int row = tblPesanan.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih pesanan yang ingin diubah jadwalnya!");
            return;
        }
        if (!"Aktif".equals(tblPesanan.getValueAt(row, 7).toString())) {
            JOptionPane.showMessageDialog(this, "Hanya pesanan berstatus Aktif yang bisa diubah.");
            return;
        }
        int idx = cmbJadwalBaru.getSelectedIndex();
        Object kursiObj = cmbKursiBaru.getSelectedItem();
        if (idx < 0 || kursiObj == null) {
            JOptionPane.showMessageDialog(this, "Pilih jadwal baru dan kursi baru yang kosong!");
            return;
        }
        int idPesan = Integer.parseInt(tblPesanan.getValueAt(row, 0).toString());
        JadwalItem it = daftarJadwal.get(idx);
        String kursi = kursiObj.toString();

        String cekSql = "SELECT COUNT(*) FROM pemesanan WHERE id_jadwal = ? AND nomor_kursi = ? AND status = 'Aktif' AND id_pesan <> ?";
        String updSql = "UPDATE pemesanan SET id_jadwal = ?, nomor_kursi = ?, total_bayar = ? WHERE id_pesan = ? AND id_user = ?";
        try (Connection conn = KoneksiDB.getConnection()) {
            try (PreparedStatement ps = conn.prepareStatement(cekSql)) {
                ps.setInt(1, it.id);
                ps.setString(2, kursi);
                ps.setInt(3, idPesan);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        JOptionPane.showMessageDialog(this, "Kursi " + kursi + " baru saja terisi!");
                        muatKursiBaru();
                        return;
                    }
                }
            }
            try (PreparedStatement ps = conn.prepareStatement(updSql)) {
                ps.setInt(1, it.id);
                ps.setString(2, kursi);
                ps.setInt(3, it.harga);
                ps.setInt(4, idPesan);
                ps.setInt(5, idMember);
                ps.executeUpdate();
            }
            JOptionPane.showMessageDialog(this, "Jadwal pesanan berhasil diubah!");
            muatPesanan();
            muatKursi();
            muatKursiBaru();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah jadwal: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnRescheduleActionPerformed

    private boolean konfirmasi(String pesan) {
        Object[] pilihan = {"Ya", "Tidak"};
        int hasil = JOptionPane.showOptionDialog(this, pesan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, pilihan, pilihan[1]);
        return hasil == 0;
    }
    
    private void btnSimpanProfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanProfilActionPerformed
        String username = txtUsernameProfil.getText().trim();
        String nama = txtNamaProfil.getText().trim();
        String hp = txtHpProfil.getText().trim();

        if (username.isEmpty() || nama.isEmpty() || hp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username, nama lengkap, dan No HP wajib diisi!");
            return;
        }
        if (!hp.matches("\\d{8,15}")) {
            JOptionPane.showMessageDialog(this, "No HP harus berupa angka (8-15 digit)!");
            return;
        }

        if (!konfirmasi("Yakin ingin menyimpan perubahan profil?")) {
            return;
        }

        String sql = "UPDATE users SET username = ?, nama_lengkap = ?, no_hp = ? WHERE id_user = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, nama);
            ps.setString(3, hp);
            ps.setInt(4, idMember);
            ps.executeUpdate();

            namaMember = nama;
            setTitle("Dashboard Member - " + namaMember);
            JOptionPane.showMessageDialog(this, "Profil berhasil diperbarui!");
        } catch (java.sql.SQLIntegrityConstraintViolationException ex) {
            JOptionPane.showMessageDialog(this, "Username sudah dipakai, silakan pilih username lain!");
            muatProfil();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan profil: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnSimpanProfilActionPerformed

    
    private void btnGantiPassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGantiPassActionPerformed
        String lama = new String(txtPassLama.getPassword());
        String baru = new String(txtPassBaru.getPassword());
        String konfirmasi = new String(txtKonfirmasiPass.getPassword());

        if (lama.isEmpty() || baru.isEmpty() || konfirmasi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom password wajib diisi!");
            return;
        }
        if (baru.length() < 3) {
            JOptionPane.showMessageDialog(this, "Password baru minimal 3 karakter!");
            return;
        }
        if (!baru.equals(konfirmasi)) {
            JOptionPane.showMessageDialog(this, "Konfirmasi password baru tidak cocok!");
            return;
        }
        if (baru.equals(lama)) {
            JOptionPane.showMessageDialog(this, "Password baru tidak boleh sama dengan password lama!");
            return;
        }

        if (!konfirmasi("Yakin ingin mengganti password?")) {
            return;
        }
        
        String cekSql = "SELECT COUNT(*) FROM users WHERE id_user = ? AND password = ?";
        String updSql = "UPDATE users SET password = ? WHERE id_user = ?";
        try (Connection conn = KoneksiDB.getConnection()) {
            try (PreparedStatement ps = conn.prepareStatement(cekSql)) {
                ps.setInt(1, idMember);
                ps.setString(2, lama);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next() || rs.getInt(1) == 0) {
                        JOptionPane.showMessageDialog(this, "Password lama salah!");
                        return;
                    }
                }
            }
            try (PreparedStatement ps = conn.prepareStatement(updSql)) {
                ps.setString(1, baru);
                ps.setInt(2, idMember);
                ps.executeUpdate();
            }
            JOptionPane.showMessageDialog(this, "Password berhasil diubah!");
            txtPassLama.setText("");
            txtPassBaru.setText("");
            txtKonfirmasiPass.setText("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah password: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnGantiPassActionPerformed

    private void btnBatalProfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalProfilActionPerformed
        muatProfil();
    }//GEN-LAST:event_btnBatalProfilActionPerformed
    
        private void muatJadwalBaru() {
        sedangMuat = true;
        cmbJadwalBaru.removeAllItems();
        for (int i = 0; i < cmbJadwal.getItemCount(); i++) {
            cmbJadwalBaru.addItem(cmbJadwal.getItemAt(i));
        }
        sedangMuat = false;
        muatKursiBaru();
    }

    private void muatKursiBaru() {
        cmbKursiBaru.removeAllItems();
        int idx = cmbJadwalBaru.getSelectedIndex();
        if (idx < 0 || idx >= daftarJadwal.size()) {
            return;
        }
        JadwalItem it = daftarJadwal.get(idx);

        Set<String> terisi = new HashSet<>();
        String sql = "SELECT nomor_kursi FROM pemesanan WHERE id_jadwal = ? AND status = 'Aktif'";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, it.id);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    terisi.add(rs.getString("nomor_kursi"));
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal cek kursi: " + ex.getMessage());
            return;
        }

        String[] huruf = {"A", "B", "C", "D"};
        int jumlah = 0;
        int baris = 1;
        while (jumlah < it.kapasitas) {
            for (String h : huruf) {
                if (jumlah >= it.kapasitas) break;
                String kursi = baris + h;
                if (!terisi.contains(kursi)) {
                    cmbKursiBaru.addItem(kursi);
                }
                jumlah++;
            }
            baris++;
        }
    }

    private void muatProfil() {
        String sql = "SELECT username, nama_lengkap, no_hp FROM users WHERE id_user = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMember);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    txtUsernameProfil.setText(rs.getString("username"));
                    txtNamaProfil.setText(rs.getString("nama_lengkap"));
                    txtHpProfil.setText(rs.getString("no_hp"));
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat profil: " + ex.getMessage());
        }
    }
    
    private void muatPesanan() {
        DefaultTableModel model = new DefaultTableModel(new String[]{
            "ID Pesan", "ID Jadwal", "Rute", "Tanggal", "Sesi", "Kursi", "Total Bayar", "Status", "Waktu Pesan"}, 0);
        tblPesanan.setModel(model);

        String sql = "SELECT p.id_pesan, p.id_jadwal, CONCAT(r.asal, ' - ', r.tujuan) AS rute, "
                + "j.tanggal, j.sesi_waktu, p.nomor_kursi, p.total_bayar, p.status, p.waktu_pesan "
                + "FROM pemesanan p JOIN jadwal j ON p.id_jadwal = j.id_jadwal "
                + "JOIN rute r ON j.id_rute = r.id_rute "
                + "WHERE p.id_user = ? ORDER BY p.id_pesan DESC";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMember);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("id_pesan"), rs.getInt("id_jadwal"), rs.getString("rute"),
                        rs.getString("tanggal"), rs.getString("sesi_waktu"), rs.getString("nomor_kursi"),
                        rs.getInt("total_bayar"), rs.getString("status"), rs.getString("waktu_pesan")});
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat pesanan: " + ex.getMessage());
        }
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MemberForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatalPesan;
    private javax.swing.JButton btnBatalProfil;
    private javax.swing.JButton btnGantiPass;
    private javax.swing.JButton btnPesan;
    private javax.swing.JButton btnReschedule;
    private javax.swing.JButton btnSimpanProfil;
    private javax.swing.JComboBox<String> cmbJadwal;
    private javax.swing.JComboBox<String> cmbJadwalBaru;
    private javax.swing.JComboBox<String> cmbKursi;
    private javax.swing.JComboBox<String> cmbKursiBaru;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblUsernameProfil;
    private javax.swing.JTable tblKursi;
    private javax.swing.JTable tblPesanan;
    private javax.swing.JTextField txtHpProfil;
    private javax.swing.JPasswordField txtKonfirmasiPass;
    private javax.swing.JTextField txtNamaProfil;
    private javax.swing.JPasswordField txtPassBaru;
    private javax.swing.JPasswordField txtPassLama;
    // End of variables declaration//GEN-END:variables
}
