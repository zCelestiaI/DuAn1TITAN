/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package poly.cafe.view;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import poly.cafe.entity.KhachHang;
import poly.cafe.repository.KhachHangRepository;
public class CustomerManagementJDialog extends javax.swing.JDialog {
private ArrayList<KhachHang> listKH = new ArrayList<>();
    private KhachHangRepository repository = new KhachHangRepository();
    private DefaultTableModel mol = new DefaultTableModel();
    private int i = -1;
    private ArrayList<KhachHang> listDeleted = new ArrayList<>();
private DefaultTableModel molDeleted = new DefaultTableModel();
    public CustomerManagementJDialog(java.awt.Frame parent, boolean modal) {
         initComponents();
        setLocationRelativeTo(null);
     listKH = repository.getAll();
       mol = new DefaultTableModel(
        new Object[][]{},
        new String[]{
            "Mã KH", "Họ tên", "SĐT", "Email", "Giới tính", "Trạng thái"
        }
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tblKhachHang.setModel(mol);
    
    molDeleted = new DefaultTableModel(
    new Object[][]{},
    new String[]{
        "Mã KH", "Họ tên", "SĐT", "Email", "Giới tính", "Trạng thái"
    }
) {
    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
};

tblKHDaXoa.setModel(molDeleted);

        fillTableDeleted();

        fillTable();
    }
    private void fillTableDeleted() {
    molDeleted = (DefaultTableModel) tblKHDaXoa.getModel();
    molDeleted.setRowCount(0);

    listDeleted = repository.getDeleted();

    for (KhachHang kh : listDeleted) {
        molDeleted.addRow(new Object[]{
            kh.getMaKhachHang(),
            kh.getTenKhachHang(),
            kh.getSoDienThoai(),
            kh.getEmail(),
            kh.isGioiTinh() ? "Nam" : "Nữ",
            "Đã xóa"
        });
    }
}
private void fillTable() {
    mol.setRowCount(0);
    
    for (KhachHang kh : listKH) {
        mol.addRow(new Object[]{
            kh.getMaKhachHang(),
            kh.getTenKhachHang(),
            kh.getSoDienThoai(),
            kh.getEmail(),
            kh.isGioiTinh() ? "Nam" : "Nữ",
          kh.isTrangThai() ? "Đang HĐ" : "Ngừng HĐ"
        });
    }
}

 private KhachHang getFormData() {
    String ma = txtMaKH.getText().trim();
    String ten = txtHoTen.getText().trim();
    String sdt = txtSDT.getText().trim();
    String email = txtEmail.getText().trim();

    // ===== RỖNG =====
    if (ma.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Mã KH không được để trống!");
        txtMaKH.requestFocus();
        return null;
    }

    if (ten.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Tên không được để trống!");
        txtHoTen.requestFocus();
        return null;
    }

    if (sdt.isEmpty()) {
        JOptionPane.showMessageDialog(this, "SĐT không được để trống!");
        txtSDT.requestFocus();
        return null;
    }

    if (email.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Email không được để trống!");
        txtEmail.requestFocus();
        return null;
    }

    // ===== FORMAT =====
    if (!sdt.matches("0\\d{9}")) {
        JOptionPane.showMessageDialog(this, "SĐT phải 10 số và bắt đầu bằng 0!");
        txtSDT.requestFocus();
        return null;
    }

    if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
        JOptionPane.showMessageDialog(this, "Email không đúng định dạng!");
        txtEmail.requestFocus();
        return null;
    }

    // ===== TẠO OBJECT =====
    KhachHang kh = new KhachHang();
    kh.setMaKhachHang(ma);
    kh.setTenKhachHang(ten);
    kh.setSoDienThoai(sdt);
    kh.setEmail(email);
    kh.setGioiTinh(rdoNam.isSelected());
    kh.setTrangThai(rdoDangHD.isSelected());

    return kh;
}

  private void clearForm() {
    txtMaKH.setText("");
    txtHoTen.setText("");
    txtSDT.setText("");
    txtEmail.setText("");
txtMaKH.setEditable(true);
    rdoNam.setSelected(true);
    rdoDangHD.setSelected(true);

    tblKhachHang.clearSelection();
    i = -1;
}

 private void showData(int i) {
    Object ma = tblKhachHang.getValueAt(i, 0);
    Object ten = tblKhachHang.getValueAt(i, 1);
    Object sdt = tblKhachHang.getValueAt(i, 2);
    Object email = tblKhachHang.getValueAt(i, 3);
    Object gt = tblKhachHang.getValueAt(i, 4);
    Object tt = tblKhachHang.getValueAt(i, 5);

    txtMaKH.setText(ma != null ? ma.toString() : "");
    txtHoTen.setText(ten != null ? ten.toString() : "");
    txtSDT.setText(sdt != null ? sdt.toString() : "");
    txtEmail.setText(email != null ? email.toString() : "");

    // giới tính
    if ("Nam".equals(gt)) {
        rdoNam.setSelected(true);
    } else {
        rdoNu.setSelected(true);
    }

    // trạng thái
    if ("Đang HĐ".equals(tt)) {
        rdoDangHD.setSelected(true);
    } else {
        rdoNgungHD.setSelected(true);
    }
}
private void search(String keyword) {
    mol.setRowCount(0);

    for (KhachHang kh : listKH) {
        if (kh.getMaKhachHang().toLowerCase().contains(keyword.toLowerCase())
                || kh.getTenKhachHang().toLowerCase().contains(keyword.toLowerCase())
                || kh.getSoDienThoai().contains(keyword)
                || kh.getEmail().toLowerCase().contains(keyword.toLowerCase())) {

            mol.addRow(new Object[]{
                kh.getMaKhachHang(),
                kh.getTenKhachHang(),
                kh.getSoDienThoai(),
                kh.getEmail(),
                kh.isGioiTinh() ? "Nam" : "Nữ",
                kh.isTrangThai() ? "Đang HĐ" : "Ngừng HĐ"
            });
        }
    }
}
private void loadData() {
    listKH = repository.getAll();          // đang hoạt động
    listDeleted = repository.getDeleted(); // đã xóa

    fillTable();
    fillTableDeleted();
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        rdoNam = new javax.swing.JRadioButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        rdoNgungHD = new javax.swing.JRadioButton();
        txtSearch = new javax.swing.JTextField();
        txtMaKH = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnThem = new javax.swing.JButton();
        txtHoTen = new javax.swing.JTextField();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        rdoNu = new javax.swing.JRadioButton();
        txtSDT = new javax.swing.JTextField();
        btnLamMoi = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        rdoDangHD = new javax.swing.JRadioButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKhachHang = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblKHDaXoa = new javax.swing.JTable();
        btnKhoiPhuc = new javax.swing.JButton();
        btnXoaVinhVien = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("QUẢN LÝ KHÁCH HÀNG");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 10, 297, -1));

        buttonGroup1.add(rdoNam);
        rdoNam.setForeground(new java.awt.Color(0, 0, 0));
        rdoNam.setText("Nam");
        jPanel1.add(rdoNam, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 380, 100, -1));

        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Mã khách hàng:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, -1, -1));

        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Tìm kiếm:");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 320, -1, -1));

        buttonGroup2.add(rdoNgungHD);
        rdoNgungHD.setForeground(new java.awt.Color(0, 0, 0));
        rdoNgungHD.setText("Ngừng HĐ");
        jPanel1.add(rdoNgungHD, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 410, -1, -1));

        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSearchKeyTyped(evt);
            }
        });
        jPanel1.add(txtSearch, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 320, 356, -1));
        jPanel1.add(txtMaKH, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 120, 351, -1));

        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Trạng thái:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 410, -1, -1));

        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Họ tên:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, -1, -1));

        btnThem.setBackground(new java.awt.Color(0, 0, 0));
        btnThem.setForeground(new java.awt.Color(255, 255, 255));
        btnThem.setText("Thêm");
        btnThem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemActionPerformed(evt);
            }
        });
        jPanel1.add(btnThem, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 130, -1, -1));
        jPanel1.add(txtHoTen, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 170, 351, -1));

        btnSua.setBackground(new java.awt.Color(0, 0, 0));
        btnSua.setForeground(new java.awt.Color(255, 255, 255));
        btnSua.setText("Sửa");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });
        jPanel1.add(btnSua, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 180, -1, -1));

        btnXoa.setBackground(new java.awt.Color(0, 0, 0));
        btnXoa.setForeground(new java.awt.Color(255, 255, 255));
        btnXoa.setText("Xóa");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });
        jPanel1.add(btnXoa, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 280, -1, -1));

        buttonGroup1.add(rdoNu);
        rdoNu.setForeground(new java.awt.Color(0, 0, 0));
        rdoNu.setText("Nữ");
        jPanel1.add(rdoNu, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 380, 100, -1));
        jPanel1.add(txtSDT, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 220, 356, -1));

        btnLamMoi.setBackground(new java.awt.Color(0, 0, 0));
        btnLamMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiActionPerformed(evt);
            }
        });
        jPanel1.add(btnLamMoi, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 230, -1, -1));

        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Email:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 280, -1, -1));
        jPanel1.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 270, 356, -1));

        buttonGroup2.add(rdoDangHD);
        rdoDangHD.setForeground(new java.awt.Color(0, 0, 0));
        rdoDangHD.setText("Đang HĐ");
        jPanel1.add(rdoDangHD, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 410, -1, -1));

        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Gi ới tính");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 380, -1, -1));

        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Số điện thoại:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, -1, -1));

        tblKhachHang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Mã KH", "Tên KH", "SĐT", "Email", "Giới tính", "Trạng thái"
            }
        ));
        tblKhachHang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKhachHangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblKhachHang);

        jTabbedPane1.addTab("Danh sách KH", jScrollPane1);

        tblKHDaXoa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Mã KH", "Tên KH", "SĐT", "Email", "Giới tính", "Trạng thái"
            }
        ));
        tblKHDaXoa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKHDaXoaMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblKHDaXoa);

        jTabbedPane1.addTab("Danh sách KH đã xóa", jScrollPane2);

        jPanel1.add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 440, 780, 410));

        btnKhoiPhuc.setBackground(new java.awt.Color(0, 0, 0));
        btnKhoiPhuc.setForeground(new java.awt.Color(255, 255, 255));
        btnKhoiPhuc.setText("Khôi phục");
        btnKhoiPhuc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKhoiPhucActionPerformed(evt);
            }
        });
        jPanel1.add(btnKhoiPhuc, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 380, -1, -1));

        btnXoaVinhVien.setBackground(new java.awt.Color(0, 0, 0));
        btnXoaVinhVien.setForeground(new java.awt.Color(255, 255, 255));
        btnXoaVinhVien.setText("Xóa vĩnh viễn");
        btnXoaVinhVien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaVinhVienActionPerformed(evt);
            }
        });
        jPanel1.add(btnXoaVinhVien, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 380, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 795, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 851, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        String ma = txtMaKH.getText().trim();
        if (ma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn khách hàng cần xóa!");
            return;
        }

        int chon = JOptionPane.showConfirmDialog(this, "Bạn có muốn xóa không?");
        if (repository.delete(ma) > 0) {
    JOptionPane.showMessageDialog(this, "Xóa thành công!");
    
    listKH = repository.getAll(); // 🔥 QUAN TRỌNG
    fillTableDeleted();
    fillTable();
    clearForm();
}
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
        clearForm();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void tblKhachHangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKhachHangMouseClicked
        i = tblKhachHang.getSelectedRow();
    if (i >= 0) {
        showData(i);
        txtMaKH.setEditable(false); // thêm dòng này
    }
    }//GEN-LAST:event_tblKhachHangMouseClicked

    private void btnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemActionPerformed
KhachHang kh = getFormData();
    if (kh == null) return;

    // CHECK TRÙNG
    if (repository.existsByMa(kh.getMaKhachHang())) {
        JOptionPane.showMessageDialog(this, "Mã KH đã tồn tại!");
        return;
    }

    if (repository.existsByEmail(kh.getEmail())) {
        JOptionPane.showMessageDialog(this, "Email đã tồn tại!");
        return;
    }

    if (repository.existsBySDT(kh.getSoDienThoai())) {
        JOptionPane.showMessageDialog(this, "SĐT đã tồn tại!");
        return;
    }

    int chon = JOptionPane.showConfirmDialog(this, "Bạn có muốn thêm không?");
    if (chon == JOptionPane.YES_OPTION) {
        if (repository.insert(kh) > 0) {
            JOptionPane.showMessageDialog(this, "Thêm thành công!");
            listKH = repository.getAll();
            fillTable();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, "Thêm thất bại!");
        }
    }
    }//GEN-LAST:event_btnThemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
       KhachHang kh = getFormData();
    if (kh == null) return;

    // CHECK TRÙNG (loại trừ chính nó)
    if (repository.existsByEmailExcludeMa(kh.getEmail(), kh.getMaKhachHang())) {
        JOptionPane.showMessageDialog(this, "Email đã tồn tại!");
        return;
    }

    if (repository.existsBySDTExcludeMa(kh.getSoDienThoai(), kh.getMaKhachHang())) {
        JOptionPane.showMessageDialog(this, "SĐT đã tồn tại!");
        return;
    }

    int chon = JOptionPane.showConfirmDialog(this, "Bạn có muốn sửa không?");
    if (chon == JOptionPane.YES_OPTION) {
        if (repository.update(kh) > 0) {
            JOptionPane.showMessageDialog(this, "Sửa thành công!");
            listKH = repository.getAll();
            fillTable();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, "Sửa thất bại!");
        }
    }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void txtSearchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyTyped
        search(txtSearch.getText());
    }//GEN-LAST:event_txtSearchKeyTyped

    private void btnKhoiPhucActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKhoiPhucActionPerformed
        int row = tblKHDaXoa.getSelectedRow();

    if (row < 0) {
        JOptionPane.showMessageDialog(this, "Hãy qua tab KH bị xóa để khôi phục KH!");
        return;
    }

    String ma = tblKHDaXoa.getValueAt(row, 0).toString();

    int chon = JOptionPane.showConfirmDialog(this, "Khôi phục khách hàng này?");
    if (chon == JOptionPane.YES_OPTION) {
        if (repository.restore(ma) > 0) {
            JOptionPane.showMessageDialog(this, "Khôi phục thành công!");

            // reload cả 2 bảng
            listKH = repository.getAll();
            fillTable();

            fillTableDeleted();
        } else {
            JOptionPane.showMessageDialog(this, "Khôi phục thất bại!");
        }
    }
    }//GEN-LAST:event_btnKhoiPhucActionPerformed

    private void tblKHDaXoaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKHDaXoaMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tblKHDaXoaMouseClicked

    private void btnXoaVinhVienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaVinhVienActionPerformed
         int row = tblKHDaXoa.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Chọn khách hàng cần xóa!");
        return;
    }

    String ma = tblKHDaXoa.getValueAt(row, 0).toString();

    // ===== CONFIRM LẦN 1 =====
    int confirm1 = JOptionPane.showConfirmDialog(
            this,
            "Xóa vĩnh viễn khách hàng này?\nKHÔNG THỂ KHÔI PHỤC!",
            "Cảnh báo",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm1 != JOptionPane.YES_OPTION) return;

    // ===== CONFIRM LẦN 2 =====
    int confirm2 = JOptionPane.showConfirmDialog(
            this,
            "Bạn CHẮC CHẮN muốn xóa khách hàng [" + ma + "] không?",
            "Xác nhận lần 2",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm2 != JOptionPane.YES_OPTION) return;

    // ===== THỰC HIỆN XÓA =====
    if (repository.deletePermanently(ma) > 0) {
        JOptionPane.showMessageDialog(this, "Xóa vĩnh viễn thành công!");

        // reload data
        loadData();
    } else {
        JOptionPane.showMessageDialog(this, "Xóa thất bại!");
    }
    }//GEN-LAST:event_btnXoaVinhVienActionPerformed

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
            java.util.logging.Logger.getLogger(CustomerManagementJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CustomerManagementJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CustomerManagementJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CustomerManagementJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                CustomerManagementJDialog dialog = new CustomerManagementJDialog(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btnKhoiPhuc;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXoaVinhVien;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JRadioButton rdoDangHD;
    private javax.swing.JRadioButton rdoNam;
    private javax.swing.JRadioButton rdoNgungHD;
    private javax.swing.JRadioButton rdoNu;
    private javax.swing.JTable tblKHDaXoa;
    private javax.swing.JTable tblKhachHang;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtHoTen;
    private javax.swing.JTextField txtMaKH;
    private javax.swing.JTextField txtSDT;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
