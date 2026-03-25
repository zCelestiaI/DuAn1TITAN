/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package poly.cafe.view;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import poly.cafe.entity.HoaDon;
import poly.cafe.entity.HoaDonChiTiet;
import poly.cafe.repository.BanHangRepository;
import poly.cafe.repository.HoaDonChiTietRepository;
import poly.cafe.repository.HoaDonComboRepository;
import poly.cafe.repository.HoaDonRepository;
import poly.cafe.util.DBConnect;
public class BanHangJDialog extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BanHangJDialog.class.getName());

    private BanHangRepository banHangRepo = new BanHangRepository();
    private HoaDonRepository hoaDonRepo = new HoaDonRepository();
    private HoaDonChiTietRepository hdctRepo = new HoaDonChiTietRepository();
    private HoaDonComboRepository comboRepo = new HoaDonComboRepository();
    private HoaDonChiTietRepository hoaDonChiTietRepo = new HoaDonChiTietRepository();

    private DefaultTableModel molSP = new DefaultTableModel();
    private DefaultTableModel molGio = new DefaultTableModel();

    private int i = -1;

    public BanHangJDialog(java.awt.Frame parent, boolean modal) {
    super(parent, modal);
    initComponents();
    setLocationRelativeTo(null);

    molSP = (DefaultTableModel) tblSanPhamBan.getModel();
    molSP.setColumnIdentifiers(new Object[]{
        "Mã SPCT", "Mã SP", "Màu", "Size", "Giá bán", "Tồn kho"
    });

    molGio = (DefaultTableModel) tblGioHang.getModel();
    molGio.setColumnIdentifiers(new Object[]{
        "Mã SPCT", "Số lượng", "Đơn giá", "Thành tiền"
    });

    loadCboNhanVien();
    loadCboKhachHang();
    loadCboHTTT();
    fillTableSanPhamBan();
    txtTongTien.setEditable(false);
}

    private String taoMaHDCT(int index) {
        return "HDCT" + String.format("%03d", index + 1);
    }

    private void loadCboNhanVien() {
        cboNhanVien.removeAllItems();
        ArrayList<String> list = comboRepo.getMaNhanVien();
        for (String s : list) {
            cboNhanVien.addItem(s);
        }
    }

    private void loadCboKhachHang() {
        cboKhachHang.removeAllItems();
        ArrayList<String> list = comboRepo.getMaKhachHang();
        for (String s : list) {
            cboKhachHang.addItem(s);
        }
    }

    private void loadCboHTTT() {
        cboHTTT.removeAllItems();
        ArrayList<String> list = comboRepo.getMaHTTT();
        for (String s : list) {
            cboHTTT.addItem(s);
        }
    }

    private void fillTableSanPhamBan() {
        molSP.setRowCount(0);
        ArrayList<Object[]> list = banHangRepo.getSanPhamBan();

        for (Object[] row : list) {
            molSP.addRow(row);
        }
    }

    private void tinhTongTien() {
        double tong = 0;

        for (int row = 0; row < tblGioHang.getRowCount(); row++) {
            tong += Double.parseDouble(tblGioHang.getValueAt(row, 3).toString());
        }

        txtTongTien.setText(String.valueOf(tong));
    }

    private void clearFormBanHang() {
        txtMaHD.setText("");
        txtTongTien.setText("");

        if (cboNhanVien.getItemCount() > 0) {
            cboNhanVien.setSelectedIndex(0);
        }
        if (cboKhachHang.getItemCount() > 0) {
            cboKhachHang.setSelectedIndex(0);
        }
        if (cboHTTT.getItemCount() > 0) {
            cboHTTT.setSelectedIndex(0);
        }

        molGio.setRowCount(0);
    }
    public int getIdSPCT(String maSPCT) {
    String sql = "SELECT id FROM San_pham_chi_tiet WHERE ma_san_pham_chi_tiet = ?";
    try (
        Connection con = DBConnect.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
    ) {
        ps.setString(1, maSPCT);
        var rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt("id");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return -1;
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        btnXoaKhoiGio = new javax.swing.JButton();
        cboNhanVien = new javax.swing.JComboBox<>();
        btnThanhToan = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        btnLamMoi = new javax.swing.JButton();
        cboHTTT = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        txtTongTien = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSanPhamBan = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        txtMaHD = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblGioHang = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        cboKhachHang = new javax.swing.JComboBox<>();
        btnThemVaoGio = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel3.setText("Nhân viên:");

        btnXoaKhoiGio.setText("Xóa");
        btnXoaKhoiGio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaKhoiGioActionPerformed(evt);
            }
        });

        btnThanhToan.setText("Thanh toán");
        btnThanhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThanhToanActionPerformed(evt);
            }
        });

        jLabel4.setText("HTTT:");

        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });

        jLabel5.setText("Tổng tiền:");

        tblSanPhamBan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Mã SPCT", "Mã SP", "Màu", "Size", "Giá bán", "Số lượng tồn"
            }
        ));
        jScrollPane1.setViewportView(tblSanPhamBan);

        jLabel1.setText("Mã hóa đơn:");

        tblGioHang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mã SPCT", "Số lượng", "Đơn giá", "Thành tiền"
            }
        ));
        jScrollPane2.setViewportView(tblGioHang);

        jLabel2.setText("Khách hàng:");

        btnThemVaoGio.setText("Thêm");
        btnThemVaoGio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemVaoGioActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(62, 62, 62)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addGap(46, 46, 46)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtMaHD)
                            .addComponent(cboKhachHang, 0, 303, Short.MAX_VALUE)
                            .addComponent(cboNhanVien, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cboHTTT, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtTongTien))
                        .addGap(61, 61, 61)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnThemVaoGio)
                            .addComponent(btnXoaKhoiGio)
                            .addComponent(btnThanhToan)
                            .addComponent(btnLamMoi)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtMaHD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnThemVaoGio))
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cboKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoaKhoiGio))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cboNhanVien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnThanhToan))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cboHTTT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLamMoi))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtTongTien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnXoaKhoiGioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaKhoiGioActionPerformed
        int row = tblGioHang.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Chọn dòng trong giỏ hàng để xóa!");
            return;
        }

        molGio.removeRow(row);
        tinhTongTien();
    }//GEN-LAST:event_btnXoaKhoiGioActionPerformed

    private void btnThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThanhToanActionPerformed
        String maHoaDon = txtMaHD.getText().trim();
        String maNhanVien = cboNhanVien.getSelectedItem() == null ? "" : cboNhanVien.getSelectedItem().toString();
        String maKhachHang = cboKhachHang.getSelectedItem() == null ? "" : cboKhachHang.getSelectedItem().toString();
        String maHTTT = cboHTTT.getSelectedItem() == null ? "" : cboHTTT.getSelectedItem().toString();

        if (maHoaDon.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống mã hóa đơn!");
            return;
        }

        if (tblGioHang.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Giỏ hàng đang trống!");
            return;
        }

        double tongTien = Double.parseDouble(txtTongTien.getText().trim());

        HoaDon hd = new HoaDon();
        hd.setMaHoaDon(maHoaDon);
        hd.setMaNhanVien(maNhanVien);
        hd.setMaKhachHang(maKhachHang);
        hd.setMaHTTT(maHTTT);
        hd.setNgayTao(new Date());
        hd.setTongTien(tongTien);
        hd.setGhiChu("Thanh toán tại quầy");
        hd.setTrangThai("Đã thanh toán");

        boolean themHD = hoaDonRepo.add(hd);

        if (!themHD) {
            JOptionPane.showMessageDialog(this, "Tạo hóa đơn thất bại!");
            return;
        }

        boolean allSuccess = true;

       for (int row = 0; row < tblGioHang.getRowCount(); row++) {
    String maSPCT = tblGioHang.getValueAt(row, 0).toString();
    int soLuong = Integer.parseInt(tblGioHang.getValueAt(row, 1).toString());
    double donGia = Double.parseDouble(tblGioHang.getValueAt(row, 2).toString());

    HoaDonChiTiet hdct = new HoaDonChiTiet();

    // 🔥 lấy id
    int idHoaDon = hoaDonRepo.getIdByMaHD(maHoaDon);
    int idSPCT = banHangRepo.getIdSPCT(maSPCT);

    // 🔥 set đúng theo DB mới
    hdct.setIdHoaDon(idHoaDon);
    hdct.setIdSPCT(idSPCT);
    hdct.setSoLuong(soLuong);
    hdct.setDonGia(donGia);

    // ✅ chỉ gọi 1 lần thôi
    boolean themHDCT = hdctRepo.add(hdct);

    if (!themHDCT) {
        allSuccess = false;
    } else {
        int soLuongCu = banHangRepo.getSoLuongByMaSPCT(maSPCT);
        int soLuongMoi = soLuongCu - soLuong;

        boolean capNhatSoLuong = banHangRepo.updateSoLuongSPCT(maSPCT, soLuongMoi);
        if (!capNhatSoLuong) {
            allSuccess = false;
        }
    }
}
       
    }//GEN-LAST:event_btnThanhToanActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        clearFormBanHang();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnThemVaoGioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemVaoGioActionPerformed
        int row = tblSanPhamBan.getSelectedRow();

        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Chọn sản phẩm để thêm vào giỏ!");
            return;
        }

        String maSPCT = tblSanPhamBan.getValueAt(row, 0).toString();
        double donGia = Double.parseDouble(tblSanPhamBan.getValueAt(row, 4).toString());
        int tonKho = Integer.parseInt(tblSanPhamBan.getValueAt(row, 5).toString());

        String input = JOptionPane.showInputDialog(this, "Nhập số lượng:");
        if (input == null || input.trim().isEmpty()) {
            return;
        }

        int soLuong;
        try {
            soLuong = Integer.parseInt(input);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Số lượng phải là số!");
            return;
        }

        if (soLuong <= 0 || soLuong > tonKho) {
            JOptionPane.showMessageDialog(this, "Số lượng không hợp lệ!");
            return;
        }

        double thanhTien = soLuong * donGia;

        molGio.addRow(new Object[]{
            maSPCT, soLuong, donGia, thanhTien
        });

        tinhTongTien();
    }//GEN-LAST:event_btnThemVaoGioActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(BanHangJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BanHangJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BanHangJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BanHangJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                BanHangJDialog dialog = new BanHangJDialog(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnThanhToan;
    private javax.swing.JButton btnThemVaoGio;
    private javax.swing.JButton btnXoaKhoiGio;
    private javax.swing.JComboBox<String> cboHTTT;
    private javax.swing.JComboBox<String> cboKhachHang;
    private javax.swing.JComboBox<String> cboNhanVien;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblGioHang;
    private javax.swing.JTable tblSanPhamBan;
    private javax.swing.JTextField txtMaHD;
    private javax.swing.JTextField txtTongTien;
    // End of variables declaration//GEN-END:variables
}
