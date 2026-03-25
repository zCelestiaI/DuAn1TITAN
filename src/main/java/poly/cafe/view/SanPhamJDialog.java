package poly.cafe.view;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import poly.cafe.entity.ChatLieu;
import poly.cafe.entity.KieuDang;
import poly.cafe.entity.SanPham;
import poly.cafe.repository.ChatLieuRepository;
import poly.cafe.repository.KieuDangRepository;
import poly.cafe.repository.SanPhamRepository;
import poly.cafe.entity.MauSac;
import poly.cafe.repository.KichThuoc;
import poly.cafe.repository.MauSacRepository;
import poly.cafe.repository.KichThuocRepository;

import poly.cafe.entity.SanPhamChiTiet;
import poly.cafe.repository.SanPhamChiTietRepository;

public class SanPhamJDialog extends javax.swing.JDialog {

 // =========================================================
    // PHẦN 1: KHAI BÁO BIẾN CHO BẢNG VÀ COMBOBOX
    // =========================================================
    private DefaultTableModel dtmSanPham;
    private DefaultTableModel dtmChatLieu;
    private DefaultTableModel dtmKieuDang;
    private DefaultTableModel dtmMauSac;
    private DefaultTableModel dtmKichThuoc;
    private DefaultComboBoxModel<String> dtcc;
    private DefaultComboBoxModel<String> dtck;
    
// Khai báo riêng cho phần Sản Phẩm Chi Tiết (SPCT)
    private DefaultTableModel dtmSPCT;
    private DefaultComboBoxModel<String> dcbSanPhamSPCT;
    private DefaultComboBoxModel<String> dcbMauSacSPCT;
    private DefaultComboBoxModel<String> dcbKichThuocSPCT;

    // =========================================================
    // PHẦN 2: KHAI BÁO REPOSITORY ĐỂ TƯƠNG TÁC DATABASE
    // =========================================================
    private final MauSacRepository msr = new MauSacRepository();
    private final KichThuocRepository ktr = new KichThuocRepository();
    private final SanPhamRepository spr = new SanPhamRepository();
    private final ChatLieuRepository clr = new ChatLieuRepository();
    private final KieuDangRepository kdr = new KieuDangRepository();
    private final SanPhamChiTietRepository spctr = new SanPhamChiTietRepository();

    // =========================================================
    // PHẦN 3: KHAI BÁO LIST CHỨA DỮ LIỆU TỪ DATABASE & BIẾN TẠM
    // =========================================================
    private List<SanPham> dsSanPham;
    private List<ChatLieu> dsChatLieu;
    private List<KieuDang> dsKieuDang;
    private List<MauSac> dsMauSac;
    private List<KichThuoc> dsKichThuoc;
    private List<SanPhamChiTiet> dsSPCT;
    private List<SanPhamChiTiet> dsSPCTAll;
    
    // Các biến lưu trữ ID khi click vào một dòng trên bảng
    private int selectedMauSacId = -1;
    private int selectedKichThuocId = -1;
    private int selectedChatLieuId = -1;
    private int selectedKieuDangId = -1;
    private int selectedSPCTId = -1;
    private boolean syncingSPCTCombos = false;
    private javax.swing.ButtonGroup buttonGroupSPCT;

    public SanPhamJDialog(java.awt.Frame parent, boolean modal) {
      super(parent, modal);
        initComponents(); // Hàm này do NetBeans tự sinh ra để vẽ giao diện
        initCustom();     // Hàm custom của chúng ta để cài đặt thêm
    }

    // =========================================================
    // PHẦN 5: CÁC HÀM CẤU HÌNH & LOAD DỮ LIỆU BAN ĐẦU
    // =========================================================
    // Hàm này cấu hình model cho table, combobox, gán sự kiện tìm kiếm...
   private void initCustom() {
dtmSanPham = (DefaultTableModel) tblSanPham1.getModel();
        dtmChatLieu = (DefaultTableModel) tblCHATLIEU.getModel();
        dtmKieuDang = (DefaultTableModel) tblKIEUDANG.getModel();
        dtmSPCT = (DefaultTableModel) tblSanPhamChiTiet.getModel();

        dtmMauSac = (DefaultTableModel) tblMauSac.getModel();
        dtmKichThuoc = (DefaultTableModel) tblKichThuoc.getModel();
        dcbSanPhamSPCT = (DefaultComboBoxModel<String>) cboSanPhamSPCT.getModel();
        dcbMauSacSPCT = (DefaultComboBoxModel<String>) cboMauSacSPCT.getModel();
        dcbKichThuocSPCT = (DefaultComboBoxModel<String>) cboKichThuocSPCT.getModel();

        dtcc = (DefaultComboBoxModel<String>) cbChatLieu.getModel();
        dtck = (DefaultComboBoxModel<String>) cbKieuDang.getModel();

        tblSanPham1.setRowSelectionAllowed(true);
        tblSanPham1.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblSanPham1.setDefaultEditor(Object.class, null);
        tblSanPham1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() >= 2 && javax.swing.SwingUtilities.isLeftMouseButton(evt)) {
                    handleSanPhamDoubleClick(evt);
                }
            }
        });

        buttonGroup1.add(rbDANG);
        buttonGroup1.add(rbNGUNG);
        rbDANG.setSelected(true);

        txtID.setEditable(false);
        
        // Cấu hình Group cho Radio Button Trạng thái SPCT (ĐÃ FIX LỖI ĐỎ Ở ĐÂY)
        buttonGroupSPCT = new javax.swing.ButtonGroup();
        buttonGroupSPCT.add(rdoConHangSPCT);
        buttonGroupSPCT.add(rdoHetHangSPCT);
        rdoConHangSPCT.setSelected(true);

        txtIdSPCT.setEditable(false);

        // Bắt sự kiện gõ phím để tìm kiếm Real-time
        txtTimKiemSPCT.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                timKiemSPCT();
            }
        });
        txtTIMKIEMKIEUDANG.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                timKiemKieuDang();
            }
        });
        txtTimKiemMauSac.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                timKiemMauSac();
            }
        });
        txtTimKiemMauSac1.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                timKiemKichThuoc();
            }
        });
        rdoConHangSPCT.addActionListener(e -> applySPCTStatusFilter());
        rdoHetHangSPCT.addActionListener(e -> applySPCTStatusFilter());

        loadData(); // Gọi hàm tải dữ liệu lên
    }
   
   
   private void loadData() {
    dsSanPham = spr.getAll();
        dsChatLieu = clr.getAll();
        dsKieuDang = kdr.getAll();
        dsMauSac = msr.getAll();
        dsKichThuoc = ktr.getAll();
        dsSPCTAll = spctr.getAll();
        dsSPCT = new ArrayList<>(dsSPCTAll);
        
        applySPCTStatusFilter();
        showTableSanPham(dsSanPham);
        showTableChat(dsChatLieu);
        showTableKieuDang(dsKieuDang);
        showTableMauSac(dsMauSac);
        showTableKichThuoc(dsKichThuoc);

        loadComboSanPhamSPCT();
        loadComboMauSacSPCT();
        loadComboKichThuocSPCT();
        loadComboChatLieu();
        loadComboKieuDang();
}
//    spct
   
  private void loadComboSanPhamSPCT() {
        dcbSanPhamSPCT.removeAllElements();
        cboMaSanPham.removeAllItems();
        for (SanPham sp : dsSanPham) {
            dcbSanPhamSPCT.addElement(sp.getTen_san_pham());
            cboMaSanPham.addItem(sp.getMa_san_pham());
        }
    }

private void loadComboMauSacSPCT() {
        dcbMauSacSPCT.removeAllElements();
        for (MauSac ms : dsMauSac) {
            dcbMauSacSPCT.addElement(ms.getTen_mau_sac());
        }
    }

private void loadComboKichThuocSPCT() {
        dcbKichThuocSPCT.removeAllElements();
        for (KichThuoc kt : dsKichThuoc) {
            dcbKichThuocSPCT.addElement(kt.getTen_kich_thuoc());
        }
    }

private void loadComboChatLieu() {
        dtcc.removeAllElements();
        for (ChatLieu c : dsChatLieu) {
            dtcc.addElement(c.getTen_chat_lieu());
        }
    }

private void loadComboKieuDang() {
        dtck.removeAllElements();
        for (KieuDang k : dsKieuDang) {
            dtck.addElement(k.getTen_kieu_dang());
        }
    }

// =========================================================
    // PHẦN 7: CÁC HÀM GETTER (LẤY ID HOẶC TÊN TỪ COMBOBOX/LIST)
    // =========================================================
    private SanPham getSelectedSanPhamSPCT() {
        int index = cboSanPhamSPCT.getSelectedIndex();
        if (index < 0 || index >= dsSanPham.size()) return null;
        return dsSanPham.get(index);
    }

    private int getSelectedSanPhamIdSPCT() {
        SanPham sp = getSelectedSanPhamSPCT();
        return sp == null ? -1 : sp.getId();
    }

private int getSelectedChatLieuIdSPCT() {
        SanPham sp = getSelectedSanPhamSPCT();
        return sp == null ? -1 : sp.getId_chat_lieu();
    }

    private int getSelectedKieuDangIdSPCT() {
        SanPham sp = getSelectedSanPhamSPCT();
        return sp == null ? -1 : sp.getId_kieu_dang();
    }

private int getSelectedMauSacIdSPCT() {
        int index = cboMauSacSPCT.getSelectedIndex();
        if (index < 0 || index >= dsMauSac.size()) return -1;
        return dsMauSac.get(index).getId();
    }

    private int getSelectedKichThuocIdSPCT() {
        int index = cboKichThuocSPCT.getSelectedIndex();
        if (index < 0 || index >= dsKichThuoc.size()) return -1;
        return dsKichThuoc.get(index).getId();
    }

private String getTenSanPhamByIdSPCT(int id) {
        for (SanPham sp : dsSanPham) {
            if (sp.getId() == id) return sp.getTen_san_pham();
        }
        return "";
    }

private String getMaSanPhamByIdSPCT(int id) {
        for (SanPham sp : dsSanPham) {
            if (sp.getId() == id) return sp.getMa_san_pham();
        }
        return "";
    }

private String getTenChatLieuByIdSPCT(int id) {
        for (ChatLieu cl : dsChatLieu) {
            if (cl.getId() == id) return cl.getTen_chat_lieu();
        }
        return "";
    }

private String getTenKieuDangByIdSPCT(int id) {
        for (KieuDang kd : dsKieuDang) {
            if (kd.getId() == id) return kd.getTen_kieu_dang();
        }
        return "";
    }

private String getTenMauSacByIdSPCT(int id) {
        for (MauSac ms : dsMauSac) {
            if (ms.getId() == id) return ms.getTen_mau_sac();
        }
        return "";
    }

private String getTenKichThuocByIdSPCT(int id) {
        for (KichThuoc kt : dsKichThuoc) {
            if (kt.getId() == id) return kt.getTen_kich_thuoc();
        }
        return "";
    }

private String getTenChatLieuById(int id) {
        for (ChatLieu c : dsChatLieu) {
            if (c.getId() == id) {
                return c.getTen_chat_lieu();
            }
        }
        return "";
    }

private String getTenKieuDangById(int id) {
        for (KieuDang k : dsKieuDang) {
            if (k.getId() == id) {
                return k.getTen_kieu_dang();
            }
        }
        return "";
    }

private int getSelectedChatLieuId() {
        int index = cbChatLieu.getSelectedIndex();
        if (index < 0 || index >= dsChatLieu.size()) {
            return -1;
        }
        return dsChatLieu.get(index).getId();
    }

private int getSelectedKieuDangId() {
        int index = cbKieuDang.getSelectedIndex();
        if (index < 0 || index >= dsKieuDang.size()) {
            return -1;
        }
        return dsKieuDang.get(index).getId();
    }
// =========================================================
    // PHẦN 8: CÁC HÀM HIỂN THỊ DỮ LIỆU LÊN BẢNG (TABLE)
    // =========================================================
    private void showTableSPCT(List<SanPhamChiTiet> list) {
        dtmSPCT.setRowCount(0);
        int stt = 1;
        for (SanPhamChiTiet x : list) {
            dtmSPCT.addRow(new Object[]{
                stt++,
                x.getMa_spct(),
                getMaSanPhamByIdSPCT(x.getId_san_pham()),
                getTenSanPhamByIdSPCT(x.getId_san_pham()),
                getTenKieuDangByIdSPCT(x.getId_kieu_dang()),
                getTenMauSacByIdSPCT(x.getId_mau_sac()),
                getTenKichThuocByIdSPCT(x.getId_kich_thuoc()),
                x.getDon_gia(),
                x.getSo_luong(),
                getTenChatLieuByIdSPCT(x.getId_chat_lieu()),
                x.isTrang_thai() ? "Còn hàng" : "Hết hàng"
            });
        }
    }

private void showTableSanPham(List<SanPham> list) {
        dtmSanPham.setRowCount(0);
        for (SanPham s : list) {
            dtmSanPham.addRow(new Object[]{
                s.getId(),
                s.getMa_san_pham(),
                s.getTen_san_pham(),
                getTenChatLieuById(s.getId_chat_lieu()),
                getTenKieuDangById(s.getId_kieu_dang()),
                s.isTrang_thai() ? "Đang bán" : "Ngừng bán"
            });
        }
    }

private void showTableChat(List<ChatLieu> list) {
        dtmChatLieu.setRowCount(0);
        for (ChatLieu c : list) {
            dtmChatLieu.addRow(new Object[]{
                c.getMa_chat_lieu(),
                c.getTen_chat_lieu()
            });
        }
    }

private void showTableKieuDang(List<KieuDang> list) {
        dtmKieuDang.setRowCount(0);
        for (KieuDang k : list) {
            dtmKieuDang.addRow(new Object[]{
                k.getMa_kieu_dang(),
                k.getTen_kieu_dang()
            });
        }
    }

private void showTableMauSac(List<MauSac> list) {
        dtmMauSac.setRowCount(0);
        for (MauSac ms : list) {
            dtmMauSac.addRow(new Object[]{
                ms.getMa_mau_sac(),
                ms.getTen_mau_sac()
            });
        }
    }

private void showTableKichThuoc(List<KichThuoc> list) {
        dtmKichThuoc.setRowCount(0);
        for (KichThuoc kt : list) {
            dtmKichThuoc.addRow(new Object[]{
                kt.getMa_kich_thuoc(),
                kt.getTen_kich_thuoc()
            });
        }
    }

    private void applySPCTStatusFilter() {
        if (dsSPCTAll == null) {
            return;
        }
        if (rdoConHangSPCT.isSelected()) {
            dsSPCT = dsSPCTAll.stream().filter(SanPhamChiTiet::isTrang_thai).toList();
        } else if (rdoHetHangSPCT.isSelected()) {
            dsSPCT = dsSPCTAll.stream().filter(x -> !x.isTrang_thai()).toList();
        } else {
            dsSPCT = new ArrayList<>(dsSPCTAll);
        }
        showTableSPCT(dsSPCT);
    }


    // PHẦN 9: CÁC HÀM CLICK VÀO BẢNG HIỂN THỊ LÊN FORM (FILL FORM)
    // =========================================================
    // ĐÃ FIX: Sửa gọi nhầm txtIdSPCT thành txtMaSPCT
    private void fillFormSPCT(SanPhamChiTiet x) {
        selectedSPCTId = x.getId();
        txtIdSPCT.setText(String.valueOf(x.getId()));
        txtMaSPCT.setText(x.getMa_spct()); 
        txtDonGiaSPCT.setText(String.valueOf(x.getDon_gia()));
        txtSoLuongSPCT.setText(String.valueOf(x.getSo_luong()));

        cboSanPhamSPCT.setSelectedItem(getTenSanPhamByIdSPCT(x.getId_san_pham()));
        cboMauSacSPCT.setSelectedItem(getTenMauSacByIdSPCT(x.getId_mau_sac()));
        cboKichThuocSPCT.setSelectedItem(getTenKichThuocByIdSPCT(x.getId_kich_thuoc()));

        if (x.isTrang_thai()) {
            rdoConHangSPCT.setSelected(true);
        } else {
            rdoHetHangSPCT.setSelected(true);
        }
    }

    
    private void fillFormSanPham(SanPham s) {
        txtID.setText(String.valueOf(s.getId()));
        txtMA.setText(s.getMa_san_pham());
        txtTEN.setText(s.getTen_san_pham());
        cbChatLieu.setSelectedItem(getTenChatLieuById(s.getId_chat_lieu()));
        cbKieuDang.setSelectedItem(getTenKieuDangById(s.getId_kieu_dang()));

        if (s.isTrang_thai()) {
            rbDANG.setSelected(true);
        } else {
            rbNGUNG.setSelected(true);
        }
    }
    
    
    private void fillFormChatLieu(ChatLieu c) {
        selectedChatLieuId = c.getId();
        txtMACHATLIEU.setText(c.getMa_chat_lieu());
        txtTENCHATLIEU.setText(c.getTen_chat_lieu());
    }
    
    private void fillFormMauSac(MauSac ms) {
        selectedMauSacId = ms.getId();
        txtMaMauSac.setText(ms.getMa_mau_sac());
        txtTenMauXac.setText(ms.getTen_mau_sac());
    }
    
    private void fillFormKichThuoc(KichThuoc kt) {
        selectedKichThuocId = kt.getId();
        txtMaKichThuoc.setText(kt.getMa_kich_thuoc());
        txtTenKichThuoc.setText(kt.getTen_kich_thuoc());
    }
    
    private void fillFormKieuDang(KieuDang k) {
        selectedKieuDangId = k.getId();
        txtMAKIEUDANG.setText(k.getMa_kieu_dang());
        txtTENKIEUDANG.setText(k.getTen_kieu_dang());
    }
    
    
// =========================================================
    // PHẦN 10: CÁC HÀM XÓA TRẮNG FORM (CLEAR FORM)
    // =========================================================
    // ĐÃ FIX: Sửa lỗi clear nhầm ô txtIdSPCT thành txtMaSPCT
    private void clearFormSPCT() {
        selectedSPCTId = -1;
        txtIdSPCT.setText("");
        txtMaSPCT.setText(""); 
        txtDonGiaSPCT.setText("");
        txtSoLuongSPCT.setText("");

        cboSanPhamSPCT.setSelectedIndex(-1);
        cboMaSanPham.setSelectedIndex(-1);
        cboMauSacSPCT.setSelectedIndex(-1);
        cboKichThuocSPCT.setSelectedIndex(-1);

        if (buttonGroupSPCT != null) {
            buttonGroupSPCT.clearSelection();
        }
        tblSanPhamChiTiet.clearSelection();
    }

    private void clearFormSanPham() {
        txtID.setText("");
        txtMA.setText("");
        txtTEN.setText("");
        if (cbChatLieu.getItemCount() > 0) cbChatLieu.setSelectedIndex(0);
        if (cbKieuDang.getItemCount() > 0) cbKieuDang.setSelectedIndex(0);
        rbDANG.setSelected(true);
        tblSanPham1.clearSelection();
    }
    
    private void clearFormChatLieu() {
        txtMACHATLIEU.setText("");
        txtTENCHATLIEU.setText("");
        selectedChatLieuId = -1;
        tblCHATLIEU.clearSelection();
    }
    
    private void clearFormKieuDang() {
        txtMAKIEUDANG.setText("");
        txtTENKIEUDANG.setText("");
        selectedKieuDangId = -1;
        tblKIEUDANG.clearSelection();
    }
    
    private void lamMoiKieuDang() {
        txtMAKIEUDANG.setText("");
        txtTENKIEUDANG.setText("");
        selectedKieuDangId = -1;
        tblKIEUDANG.clearSelection();
    }
    
    private void clearFormMauSac() {
        txtMaMauSac.setText("");
        txtTenMauXac.setText("");
        selectedMauSacId = -1;
        tblMauSac.clearSelection();
    }
    
    private void clearFormKichThuoc() {
        txtMaKichThuoc.setText("");
        txtTenKichThuoc.setText("");
        selectedKichThuocId = -1;
        tblKichThuoc.clearSelection();
    }

    // =========================================================
    // PHẦN 11: CÁC HÀM VALIDATE KIỂM TRA DỮ LIỆU ĐẦU VÀO
    // =========================================================
    // ĐÃ FIX: Lấy giá trị mã từ ô txtMaSPCT để kiểm tra
    private boolean validateSPCT() {
        String ma = txtMaSPCT.getText().trim();
        String donGiaText = txtDonGiaSPCT.getText().trim();
        String soLuongText = txtSoLuongSPCT.getText().trim();

        if (ma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống mã SPCT");
            txtMaSPCT.requestFocus(); 
            return false;
        }
        if (!isCodeWithPrefix(ma, "SPCT")) {
            JOptionPane.showMessageDialog(this, "Mã SPCT phải đúng định dạng SPCT + số (ví dụ: SPCT001)");
            txtMaSPCT.requestFocus();
            txtMaSPCT.selectAll();
            return false;
        }

        if (isDuplicateMaSPCT(ma, selectedSPCTId)) {
            JOptionPane.showMessageDialog(this, "Mã SPCT đã tồn tại");
            txtMaSPCT.requestFocus(); 
            txtMaSPCT.selectAll(); 
            return false;
        }

        if (donGiaText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống đơn giá");
            txtDonGiaSPCT.requestFocus();
            return false;
        }

        if (soLuongText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống số lượng");
            txtSoLuongSPCT.requestFocus();
            return false;
        }

        try {
            double donGia = Double.parseDouble(donGiaText);
            if (donGia <= 0) {
                JOptionPane.showMessageDialog(this, "Đơn giá phải lớn hơn 0");
                txtDonGiaSPCT.requestFocus();
                txtDonGiaSPCT.selectAll();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Đơn giá phải là số");
            txtDonGiaSPCT.requestFocus();
            txtDonGiaSPCT.selectAll();
            return false;
        }

        try {
            int soLuong = Integer.parseInt(soLuongText);
            if (soLuong < 0) {
                JOptionPane.showMessageDialog(this, "Số lượng không được âm");
                txtSoLuongSPCT.requestFocus();
                txtSoLuongSPCT.selectAll();
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số lượng phải là số nguyên");
            txtSoLuongSPCT.requestFocus();
            txtSoLuongSPCT.selectAll();
            return false;
        }

        if (getSelectedSanPhamIdSPCT() == -1 ||
            getSelectedChatLieuIdSPCT() == -1 ||
            getSelectedKieuDangIdSPCT() == -1 ||
            getSelectedMauSacIdSPCT() == -1 ||
            getSelectedKichThuocIdSPCT() == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn đầy đủ thuộc tính");
            return false;
        }

        if (isDuplicateSPCTCombination(
                getSelectedSanPhamIdSPCT(),
                getSelectedMauSacIdSPCT(),
                getSelectedKichThuocIdSPCT(),
                selectedSPCTId)) {
            JOptionPane.showMessageDialog(this, "Biến thể này đã tồn tại (trùng Sản phẩm + Màu sắc + Kích thước)");
            return false;
        }

        return true;
    }
    
    private boolean validateSanPham(boolean isUpdate) {
        String ma = txtMA.getText().trim();
        String ten = txtTEN.getText().trim();

        if (ma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống mã sản phẩm");
            txtMA.requestFocus();
            return false;
        }
        if (!isCodeWithPrefix(ma, "SP")) {
            JOptionPane.showMessageDialog(this, "Mã sản phẩm phải đúng định dạng SP + số (ví dụ: SP001)");
            txtMA.requestFocus();
            txtMA.selectAll();
            return false;
        }

        if (ten.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống tên sản phẩm");
            txtTEN.requestFocus();
            return false;
        }

        int currentId = -1;
        if (isUpdate && !txtID.getText().trim().isEmpty()) {
            currentId = Integer.parseInt(txtID.getText().trim());
        }

        if (isDuplicateMaSanPham(ma, currentId)) {
            JOptionPane.showMessageDialog(this, "Mã sản phẩm đã tồn tại");
            txtMA.requestFocus();
            txtMA.selectAll();
            return false;
        }
        if (getSelectedChatLieuId() == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn chất liệu");
            return false;
        }

        if (getSelectedKieuDangId() == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn kiểu dáng");
            return false;
        }

        SanPham spTrungThuocTinh = findDuplicateSanPhamByTenVaThuocTinh(
                ten,
                getSelectedChatLieuId(),
                getSelectedKieuDangId(),
                currentId
        );
        if (spTrungThuocTinh != null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Đã tồn tại sản phẩm trùng Tên + Chất liệu + Kiểu dáng ở mã: " + spTrungThuocTinh.getMa_san_pham()
            );
            cbChatLieu.requestFocus();
            return false;
        }

        return true;
    }
    
    private boolean validateChatLieu(boolean isUpdate) {
        String ma = txtMACHATLIEU.getText().trim();
        String ten = txtTENCHATLIEU.getText().trim();
        int currentId = isUpdate ? selectedChatLieuId : -1;

        if (ma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống mã chất liệu");
            txtMACHATLIEU.requestFocus();
            return false;
        }
        if (!isCodeWithPrefix(ma, "CL")) {
            JOptionPane.showMessageDialog(this, "Mã chất liệu phải đúng định dạng CL + số (ví dụ: CL01)");
            txtMACHATLIEU.requestFocus();
            txtMACHATLIEU.selectAll();
            return false;
        }

        if (ten.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống tên chất liệu");
            txtTENCHATLIEU.requestFocus();
            return false;
        }

        if (isDuplicateMaChatLieu(ma, currentId)) {
            JOptionPane.showMessageDialog(this, "Mã chất liệu đã tồn tại");
            txtMACHATLIEU.requestFocus();
            txtMACHATLIEU.selectAll();
            return false;
        }
        if (isDuplicateTenChatLieu(ten, currentId)) {
            JOptionPane.showMessageDialog(this, "Tên chất liệu đã tồn tại");
            txtTENCHATLIEU.requestFocus();
            txtTENCHATLIEU.selectAll();
            return false;
        }

        return true;
    }
    
    private boolean validateKieuDang(boolean isUpdate) {
        String ma = txtMAKIEUDANG.getText().trim();
        String ten = txtTENKIEUDANG.getText().trim();
        int currentId = isUpdate ? selectedKieuDangId : -1;

        if (ma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống mã kiểu dáng");
            txtMAKIEUDANG.requestFocus();
            return false;
        }
        if (!isCodeWithPrefix(ma, "KD")) {
            JOptionPane.showMessageDialog(this, "Mã kiểu dáng phải đúng định dạng KD + số (ví dụ: KD01)");
            txtMAKIEUDANG.requestFocus();
            txtMAKIEUDANG.selectAll();
            return false;
        }

        if (ten.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống tên kiểu dáng");
            txtTENKIEUDANG.requestFocus();
            return false;
        }

        if (isDuplicateMaKieuDang(ma, currentId)) {
            JOptionPane.showMessageDialog(this, "Mã kiểu dáng đã tồn tại");
            txtMAKIEUDANG.requestFocus();
            txtMAKIEUDANG.selectAll();
            return false;
        }
        if (isDuplicateTenKieuDang(ten, currentId)) {
            JOptionPane.showMessageDialog(this, "Tên kiểu dáng đã tồn tại");
            txtTENKIEUDANG.requestFocus();
            txtTENKIEUDANG.selectAll();
            return false;
        }

        return true;
    }
    
    private boolean validateMauSac(boolean isUpdate) {
        String ma = txtMaMauSac.getText().trim();
        String ten = txtTenMauXac.getText().trim();
        int currentId = isUpdate ? selectedMauSacId : -1;

        if (ma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống mã màu sắc");
            txtMaMauSac.requestFocus();
            return false;
        }
        if (!isCodeWithPrefix(ma, "MS")) {
            JOptionPane.showMessageDialog(this, "Mã màu sắc phải đúng định dạng MS + số (ví dụ: MS01)");
            txtMaMauSac.requestFocus();
            txtMaMauSac.selectAll();
            return false;
        }

        if (ten.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống tên màu sắc");
            txtTenMauXac.requestFocus();
            return false;
        }

        if (isDuplicateMaMauSac(ma, currentId)) {
            JOptionPane.showMessageDialog(this, "Mã màu sắc đã tồn tại");
            txtMaMauSac.requestFocus();
            txtMaMauSac.selectAll();
            return false;
        }
        if (isDuplicateTenMauSac(ten, currentId)) {
            JOptionPane.showMessageDialog(this, "Tên màu sắc đã tồn tại");
            txtTenMauXac.requestFocus();
            txtTenMauXac.selectAll();
            return false;
        }

        return true;
    }
    
    private boolean validateKichThuoc(boolean isUpdate) {
        String ma = txtMaKichThuoc.getText().trim();
        String ten = txtTenKichThuoc.getText().trim();
        int currentId = isUpdate ? selectedKichThuocId : -1;

        if (ma.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống mã kích thước");
            txtMaKichThuoc.requestFocus();
            return false;
        }
        if (!isCodeWithPrefix(ma, "KT")) {
            JOptionPane.showMessageDialog(this, "Mã kích thước phải đúng định dạng KT + số (ví dụ: KT40)");
            txtMaKichThuoc.requestFocus();
            txtMaKichThuoc.selectAll();
            return false;
        }

        if (ten.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống kích thước");
            txtTenKichThuoc.requestFocus();
            return false;
        }

        if (isDuplicateMaKichThuoc(ma, currentId)) {
            JOptionPane.showMessageDialog(this, "Mã kích thước đã tồn tại");
            txtMaKichThuoc.requestFocus();
            txtMaKichThuoc.selectAll();
            return false;
        }
        if (isDuplicateTenKichThuoc(ten, currentId)) {
            JOptionPane.showMessageDialog(this, "Tên kích thước đã tồn tại");
            txtTenKichThuoc.requestFocus();
            txtTenKichThuoc.selectAll();
            return false;
        }

        if (!ten.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Kích thước phải là số nguyên");
            txtTenKichThuoc.requestFocus();
            txtTenKichThuoc.selectAll();
            return false;
        }

        int size = Integer.parseInt(ten);
        if (size < 30 || size > 50) {
            JOptionPane.showMessageDialog(this, "Kích thước giày phải trong khoảng 30 đến 50");
            txtTenKichThuoc.requestFocus();
            txtTenKichThuoc.selectAll();
            return false;
        }

        return true;
    }
    
    
// =========================================================
    // PHẦN 12: CÁC HÀM TÌM KIẾM TRÊN BẢNG (FILTER TABLE)
    // =========================================================
    private static void applyTableSearchFilter(TableRowSorter<DefaultTableModel> trs, String raw) {
        String q = raw == null ? "" : raw.trim();
        if (q.isEmpty()) {
            trs.setRowFilter(null);
        } else {
            trs.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(q)));
        }
    }
    
    // ĐÃ FIX: Hàm này trước đó bị thiếu gây lỗi Build Failure
    private void timKiemSPCT() {
        TableRowSorter<DefaultTableModel> trs = new TableRowSorter<>(dtmSPCT);
        tblSanPhamChiTiet.setRowSorter(trs);
        applyTableSearchFilter(trs, txtTimKiemSPCT.getText());
    }
    
    private void timKiemKieuDang() {
        TableRowSorter<DefaultTableModel> trs = new TableRowSorter<>(dtmKieuDang);
        tblKIEUDANG.setRowSorter(trs);
        applyTableSearchFilter(trs, txtTIMKIEMKIEUDANG.getText());
    }
    
    private void timKiemMauSac() {
        TableRowSorter<DefaultTableModel> trs = new TableRowSorter<>(dtmMauSac);
        tblMauSac.setRowSorter(trs);
        applyTableSearchFilter(trs, txtTimKiemMauSac.getText());
    }
    
    private void timKiemKichThuoc() {
        TableRowSorter<DefaultTableModel> trs = new TableRowSorter<>(dtmKichThuoc);
        tblKichThuoc.setRowSorter(trs);
        applyTableSearchFilter(trs, txtTimKiemMauSac1.getText());
    }
    
    // =========================================================
    // PHẦN 13: CÁC HÀM KIỂM TRA TRÙNG MÃ (DUPLICATE CHECKING)
    // =========================================================
    private String chuanHoaMa(String s) {
        return s == null ? "" : s.trim().toLowerCase();
    }

    private String chuanHoa(String s) {
        return s == null ? "" : s.trim().toLowerCase();
    }

    private boolean isCodeWithPrefix(String code, String prefix) {
        String value = code == null ? "" : code.trim().toUpperCase();
        return value.matches("^" + prefix + "\\d+$");
    }

    private boolean isDuplicateMaSPCT(String ma, int currentId) {
        String maCheck = chuanHoa(ma);
        List<SanPhamChiTiet> source = dsSPCTAll != null ? dsSPCTAll : dsSPCT;
        for (SanPhamChiTiet x : source) {
            if (chuanHoa(x.getMa_spct()).equals(maCheck) && x.getId() != currentId) {
                return true;
            }
        }
        return false;
    }

    private boolean isDuplicateSPCTCombination(int idSanPham, int idMauSac, int idKichThuoc, int currentId) {
        List<SanPhamChiTiet> source = dsSPCTAll != null ? dsSPCTAll : dsSPCT;
        for (SanPhamChiTiet x : source) {
            if (x.getId() == currentId) {
                continue;
            }
            if (x.getId_san_pham() == idSanPham
                    && x.getId_mau_sac() == idMauSac
                    && x.getId_kich_thuoc() == idKichThuoc) {
                return true;
            }
        }
        return false;
    }

    private void setSanPhamToSPCTForm(SanPham sanPham) {
        if (sanPham == null) {
            return;
        }
        syncingSPCTCombos = true;
        try {
            cboSanPhamSPCT.setSelectedItem(sanPham.getTen_san_pham());
            cboMaSanPham.setSelectedItem(sanPham.getMa_san_pham());
        } finally {
            syncingSPCTCombos = false;
        }
    }

    private void switchToSPCTTab() {
        // Ưu tiên chọn đúng panel tab SPCT do NetBeans sinh
        if (jPanel16 != null) {
            jTabbedPane1.setSelectedComponent(jPanel16);
            return;
        }
        for (int i = 0; i < jTabbedPane1.getTabCount(); i++) {
            String title = jTabbedPane1.getTitleAt(i);
            if ("Sản phẩm chi tiết".equalsIgnoreCase(title != null ? title.trim() : "")) {
                jTabbedPane1.setSelectedIndex(i);
                return;
            }
        }
        // Fallback nếu title bị đổi
        jTabbedPane1.setSelectedIndex(0);
    }

    private void handleSanPhamDoubleClick(java.awt.event.MouseEvent evt) {
        int viewRow = tblSanPham1.rowAtPoint(evt.getPoint());
        if (viewRow < 0) {
            return;
        }
        int modelRow = tblSanPham1.convertRowIndexToModel(viewRow);
        if (modelRow < 0 || modelRow >= dsSanPham.size()) {
            return;
        }
        SanPham spDuocChon = dsSanPham.get(modelRow);
        fillFormSanPham(spDuocChon);
        switchToSPCTTab();
        setSanPhamToSPCTForm(spDuocChon);
        dsSPCT = spctr.getBySanPhamId(spDuocChon.getId());
        showTableSPCT(dsSPCT);
        clearFormSPCT();
        setSanPhamToSPCTForm(spDuocChon);
    }

    private boolean isDuplicateMaSanPham(String ma, int currentId) {
        String maCheck = chuanHoaMa(ma);
        for (SanPham sp : dsSanPham) {
            if (chuanHoaMa(sp.getMa_san_pham()).equals(maCheck) && sp.getId() != currentId) {
                return true;
            }
        }
        return false;
    }

    private boolean isDuplicateMaChatLieu(String ma, int currentId) {
        String maCheck = chuanHoaMa(ma);
        for (ChatLieu cl : dsChatLieu) {
            if (chuanHoaMa(cl.getMa_chat_lieu()).equals(maCheck) && cl.getId() != currentId) {
                return true;
            }
        }
        return false;
    }

    private boolean isDuplicateMaKieuDang(String ma, int currentId) {
        String maCheck = chuanHoaMa(ma);
        for (KieuDang kd : dsKieuDang) {
            if (chuanHoaMa(kd.getMa_kieu_dang()).equals(maCheck) && kd.getId() != currentId) {
                return true;
            }
        }
        return false;
    }

    private boolean isDuplicateMaMauSac(String ma, int currentId) {
        String maCheck = chuanHoaMa(ma);
        for (MauSac ms : dsMauSac) {
            if (chuanHoaMa(ms.getMa_mau_sac()).equals(maCheck) && ms.getId() != currentId) {
                return true;
            }
        }
        return false;
    }

    private boolean isDuplicateMaKichThuoc(String ma, int currentId) {
        String maCheck = chuanHoaMa(ma);
        for (KichThuoc kt : dsKichThuoc) {
            if (chuanHoaMa(kt.getMa_kich_thuoc()).equals(maCheck) && kt.getId() != currentId) {
                return true;
            }
        }
        return false;
    }

    private boolean isDuplicateTenSanPham(String ten, int currentId) {
        String tenCheck = chuanHoa(ten);
        for (SanPham sp : dsSanPham) {
            if (chuanHoa(sp.getTen_san_pham()).equals(tenCheck) && sp.getId() != currentId) {
                return true;
            }
        }
        return false;
    }

    private boolean isDuplicateTenChatLieu(String ten, int currentId) {
        String tenCheck = chuanHoa(ten);
        for (ChatLieu cl : dsChatLieu) {
            if (chuanHoa(cl.getTen_chat_lieu()).equals(tenCheck) && cl.getId() != currentId) {
                return true;
            }
        }
        return false;
    }

    private boolean isDuplicateTenKieuDang(String ten, int currentId) {
        String tenCheck = chuanHoa(ten);
        for (KieuDang kd : dsKieuDang) {
            if (chuanHoa(kd.getTen_kieu_dang()).equals(tenCheck) && kd.getId() != currentId) {
                return true;
            }
        }
        return false;
    }

    private boolean isDuplicateTenMauSac(String ten, int currentId) {
        String tenCheck = chuanHoa(ten);
        for (MauSac ms : dsMauSac) {
            if (chuanHoa(ms.getTen_mau_sac()).equals(tenCheck) && ms.getId() != currentId) {
                return true;
            }
        }
        return false;
    }

    private boolean isDuplicateTenKichThuoc(String ten, int currentId) {
        String tenCheck = chuanHoa(ten);
        for (KichThuoc kt : dsKichThuoc) {
            if (chuanHoa(kt.getTen_kich_thuoc()).equals(tenCheck) && kt.getId() != currentId) {
                return true;
            }
        }
        return false;
    }

    private SanPham findDuplicateSanPhamByTenVaThuocTinh(String tenSanPham, int idChatLieu, int idKieuDang, int currentId) {
        String tenCheck = chuanHoa(tenSanPham);
        for (SanPham sp : dsSanPham) {
            if (sp.getId() == currentId) {
                continue;
            }
            if (chuanHoa(sp.getTen_san_pham()).equals(tenCheck)
                    && sp.getId_chat_lieu() == idChatLieu
                    && sp.getId_kieu_dang() == idKieuDang) {
                return sp;
            }
        }
        return null;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSanPham = new javax.swing.JTable();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel16 = new javax.swing.JPanel();
        rdoHetHangSPCT = new javax.swing.JRadioButton();
        jLabel21 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        btnThemSPCT = new javax.swing.JButton();
        btnSuaSPCT = new javax.swing.JButton();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        btnXoaSPCT = new javax.swing.JButton();
        txtDonGiaSPCT = new javax.swing.JTextField();
        rdoConHangSPCT = new javax.swing.JRadioButton();
        jLabel27 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        txtIdSPCT = new javax.swing.JTextField();
        txtTimKiemSPCT = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        jScrollPane7 = new javax.swing.JScrollPane();
        tblSanPhamChiTiet = new javax.swing.JTable();
        btnLamMoiSPCT = new javax.swing.JButton();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        cboMauSacSPCT = new javax.swing.JComboBox<>();
        cboKichThuocSPCT = new javax.swing.JComboBox<>();
        cboSanPhamSPCT = new javax.swing.JComboBox<>();
        jLabel31 = new javax.swing.JLabel();
        txtMaSPCT = new javax.swing.JTextField();
        jLabel32 = new javax.swing.JLabel();
        txtSoLuongSPCT = new javax.swing.JTextField();
        jLabel33 = new javax.swing.JLabel();
        cboMaSanPham = new javax.swing.JComboBox<>();
        jPanel5 = new javax.swing.JPanel();
        rbNGUNG = new javax.swing.JRadioButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnThem3 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        btnSua = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        cbChatLieu = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        btnXoa = new javax.swing.JButton();
        txtMA = new javax.swing.JTextField();
        cbKieuDang = new javax.swing.JComboBox<>();
        txtTEN = new javax.swing.JTextField();
        rbDANG = new javax.swing.JRadioButton();
        jLabel5 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        txtID = new javax.swing.JTextField();
        txtTimKiem = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblSanPham1 = new javax.swing.JTable();
        btnLamMoiSP = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        txtTENCHATLIEU = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtMACHATLIEU = new javax.swing.JTextField();
        btnTHEMCHAT = new javax.swing.JButton();
        btnSUACHAT = new javax.swing.JButton();
        btnXOACHAT = new javax.swing.JButton();
        btnLAMMOICHAT = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblCHATLIEU = new javax.swing.JTable();
        jLabel13 = new javax.swing.JLabel();
        txtTimKiemCHAT = new javax.swing.JTextField();
        jPanel6 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblKIEUDANG = new javax.swing.JTable();
        btnTHEMKIEUDANG = new javax.swing.JButton();
        btnSUAKIEUDANG = new javax.swing.JButton();
        btnXOAKIEUDANG = new javax.swing.JButton();
        btnLAMMOI = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        txtTENKIEUDANG = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtMAKIEUDANG = new javax.swing.JTextField();
        txtTIMKIEMKIEUDANG = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblMauSac = new javax.swing.JTable();
        btnThemMauSac = new javax.swing.JButton();
        btnSuaMauSac = new javax.swing.JButton();
        btnXoaMauSac = new javax.swing.JButton();
        btnLamMoiMauSac = new javax.swing.JButton();
        jPanel12 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        txtTenMauXac = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txtMaMauSac = new javax.swing.JTextField();
        txtTimKiemMauSac = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        tblKichThuoc = new javax.swing.JTable();
        btnThemKichThuoc = new javax.swing.JButton();
        btnSuaKichThuoc = new javax.swing.JButton();
        btnXoaKichThuoc = new javax.swing.JButton();
        btnLamMoiKichThuoc = new javax.swing.JButton();
        jPanel15 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        txtTenKichThuoc = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        txtMaKichThuoc = new javax.swing.JTextField();
        txtTimKiemMauSac1 = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();

        tblSanPham.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Mã Sản Phẩm", "Tên Sản Phẩm", "Trạng Thái"
            }
        ));
        jScrollPane1.setViewportView(tblSanPham);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jTabbedPane1.setBackground(new java.awt.Color(255, 204, 102));
        jTabbedPane1.setForeground(new java.awt.Color(153, 0, 0));
        jTabbedPane1.setTabLayoutPolicy(javax.swing.JTabbedPane.SCROLL_TAB_LAYOUT);
        jTabbedPane1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        buttonGroup1.add(rdoHetHangSPCT);
        rdoHetHangSPCT.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        rdoHetHangSPCT.setForeground(new java.awt.Color(0, 51, 255));
        rdoHetHangSPCT.setText("Hết Hàng");

        jLabel21.setBackground(new java.awt.Color(51, 102, 255));
        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(51, 102, 255));
        jLabel21.setText("Mã SPCT");

        jPanel17.setBackground(new java.awt.Color(255, 153, 51));

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(0, 0, 255));
        jLabel23.setText("Thông tin sản phẩm chi tiết");

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGap(225, 225, 225)
                .addComponent(jLabel23)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel23)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnThemSPCT.setBackground(new java.awt.Color(102, 255, 102));
        btnThemSPCT.setText("Thêm");
        btnThemSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemSPCTActionPerformed(evt);
            }
        });

        btnSuaSPCT.setBackground(new java.awt.Color(255, 51, 51));
        btnSuaSPCT.setText("Sửa");
        btnSuaSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaSPCTActionPerformed(evt);
            }
        });

        jLabel25.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(102, 102, 255));
        jLabel25.setText("Tên sản phẩm");

        jLabel26.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(51, 102, 255));
        jLabel26.setText("Đơn giá");

        btnXoaSPCT.setBackground(new java.awt.Color(102, 255, 204));
        btnXoaSPCT.setText("Xóa");
        btnXoaSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaSPCTActionPerformed(evt);
            }
        });

        buttonGroup1.add(rdoConHangSPCT);
        rdoConHangSPCT.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        rdoConHangSPCT.setForeground(new java.awt.Color(51, 102, 255));
        rdoConHangSPCT.setText("Còn hàng");
        rdoConHangSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdoConHangSPCTActionPerformed(evt);
            }
        });

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(51, 51, 255));
        jLabel27.setText("Tìm kiếm");

        jPanel18.setBackground(new java.awt.Color(255, 153, 51));

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 49, Short.MAX_VALUE)
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        txtIdSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdSPCTActionPerformed(evt);
            }
        });

        txtTimKiemSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemSPCTActionPerformed(evt);
            }
        });
        txtTimKiemSPCT.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTimKiemSPCTKeyReleased(evt);
            }
        });

        jLabel28.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(51, 102, 255));
        jLabel28.setText("Trạng thái:");

        tblSanPhamChiTiet.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "STT", "Mã SPCT", "Mã Sản Phẩm", "Tên sản phẩm", "Kiểu dáng", "Màu sắc", "Kích thước", "Đơn giá", "Số lượng", "Chất liệu", "Trạng thái"
            }
        ));
        tblSanPhamChiTiet.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        tblSanPhamChiTiet.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSanPhamChiTietMouseClicked(evt);
            }
        });
        jScrollPane7.setViewportView(tblSanPhamChiTiet);

        btnLamMoiSPCT.setBackground(new java.awt.Color(102, 255, 204));
        btnLamMoiSPCT.setText("Lam Moi");
        btnLamMoiSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiSPCTActionPerformed(evt);
            }
        });

        jLabel29.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(0, 102, 255));
        jLabel29.setText("Màu sắc");

        jLabel30.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(0, 102, 255));
        jLabel30.setText("Kích thước");

        cboMauSacSPCT.setBackground(new java.awt.Color(255, 255, 102));
        cboMauSacSPCT.setForeground(new java.awt.Color(0, 0, 255));
        cboMauSacSPCT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboMauSacSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboMauSacSPCTActionPerformed(evt);
            }
        });

        cboKichThuocSPCT.setBackground(new java.awt.Color(255, 255, 102));
        cboKichThuocSPCT.setForeground(new java.awt.Color(0, 102, 255));
        cboKichThuocSPCT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboKichThuocSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboKichThuocSPCTActionPerformed(evt);
            }
        });

        cboSanPhamSPCT.setBackground(new java.awt.Color(255, 255, 102));
        cboSanPhamSPCT.setForeground(new java.awt.Color(0, 0, 255));
        cboSanPhamSPCT.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboSanPhamSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboSanPhamSPCTActionPerformed(evt);
            }
        });

        jLabel31.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(0, 102, 255));
        jLabel31.setText("ID SPCT");

        txtMaSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMaSPCTActionPerformed(evt);
            }
        });

        jLabel32.setBackground(new java.awt.Color(51, 102, 255));
        jLabel32.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(51, 102, 255));
        jLabel32.setText("Số lượng");

        txtSoLuongSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSoLuongSPCTActionPerformed(evt);
            }
        });

        jLabel33.setBackground(new java.awt.Color(51, 102, 255));
        jLabel33.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(51, 102, 255));
        jLabel33.setText("Mã Sản Phẩm");

        cboMaSanPham.setBackground(new java.awt.Color(255, 255, 102));
        cboMaSanPham.setForeground(new java.awt.Color(0, 0, 255));
        cboMaSanPham.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboMaSanPham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboMaSanPhamActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel16Layout.createSequentialGroup()
                                    .addGap(307, 307, 307)
                                    .addComponent(txtTimKiemSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(40, 40, 40)
                                    .addComponent(btnThemSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                                    .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(jPanel16Layout.createSequentialGroup()
                                            .addComponent(jLabel30)
                                            .addGap(524, 524, 524))
                                        .addGroup(jPanel16Layout.createSequentialGroup()
                                            .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(txtMaSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGroup(jPanel16Layout.createSequentialGroup()
                                                    .addComponent(txtIdSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGap(49, 49, 49)
                                                    .addComponent(jLabel27)))
                                            .addGap(225, 225, 225)))
                                    .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(btnLamMoiSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnSuaSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnXoaSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(jPanel16Layout.createSequentialGroup()
                                    .addComponent(jLabel33)
                                    .addGap(18, 18, 18)
                                    .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(cboMauSacSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cboKichThuocSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                                                .addComponent(cboMaSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                        .addGroup(jPanel16Layout.createSequentialGroup()
                                                            .addComponent(jLabel26)
                                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                            .addComponent(txtDonGiaSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGroup(jPanel16Layout.createSequentialGroup()
                                                            .addComponent(jLabel25)
                                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                            .addComponent(cboSanPhamSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                    .addGroup(jPanel16Layout.createSequentialGroup()
                                                        .addComponent(jLabel32)
                                                        .addGap(38, 38, 38)
                                                        .addComponent(txtSoLuongSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                .addGap(135, 135, 135))))))
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel16Layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addComponent(jLabel29))
                                    .addComponent(jLabel31)
                                    .addGroup(jPanel16Layout.createSequentialGroup()
                                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel28)
                                            .addComponent(jLabel21))
                                        .addGap(66, 66, 66)
                                        .addComponent(rdoConHangSPCT)))
                                .addGap(69, 69, 69)
                                .addComponent(rdoHetHangSPCT)))
                        .addContainerGap())
                    .addComponent(jScrollPane7)))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtTimKiemSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel27)
                                .addComponent(jLabel31)
                                .addComponent(txtIdSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addComponent(btnThemSPCT)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel16Layout.createSequentialGroup()
                                    .addComponent(btnSuaSPCT)
                                    .addGap(14, 14, 14))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                                    .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(txtMaSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel21))
                                    .addGap(18, 18, 18)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtDonGiaSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel26))
                                .addGap(18, 18, 18)))
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(cboSanPhamSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(cboMaSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel33)))
                                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel16Layout.createSequentialGroup()
                                        .addGap(15, 15, 15)
                                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel30)
                                            .addComponent(cboKichThuocSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel29)
                                            .addComponent(cboMauSacSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel16Layout.createSequentialGroup()
                                        .addGap(29, 29, 29)
                                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel32)
                                            .addComponent(txtSoLuongSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addGroup(jPanel16Layout.createSequentialGroup()
                                .addComponent(btnXoaSPCT)
                                .addGap(18, 18, 18)
                                .addComponent(btnLamMoiSPCT)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rdoConHangSPCT)
                            .addComponent(jLabel28)
                            .addComponent(rdoHetHangSPCT))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jTabbedPane1.addTab("Sản phẩm chi tiết", jPanel16);

        rbNGUNG.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        rbNGUNG.setForeground(new java.awt.Color(0, 51, 255));
        rbNGUNG.setText("Ngừng bán");

        jLabel4.setBackground(new java.awt.Color(51, 102, 255));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 102, 255));
        jLabel4.setText("ID");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 102, 255));
        jLabel7.setText("ID Chất liệu");

        jPanel2.setBackground(new java.awt.Color(255, 153, 51));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 255));
        jLabel1.setText("Sản Phẩm");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(374, 374, 374)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        btnThem3.setBackground(new java.awt.Color(102, 255, 102));
        btnThem3.setText("Thêm");
        btnThem3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThem3ActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 102, 255));
        jLabel8.setText("ID Kiểu dáng");

        btnSua.setBackground(new java.awt.Color(255, 51, 51));
        btnSua.setText("Sửa");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 255));
        jLabel2.setText("Mã sản phẩm");

        cbChatLieu.setBackground(new java.awt.Color(255, 255, 102));
        cbChatLieu.setForeground(new java.awt.Color(0, 0, 255));
        cbChatLieu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbChatLieu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbChatLieuActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 102, 255));
        jLabel3.setText("Tên sản phẩm");

        btnXoa.setBackground(new java.awt.Color(102, 255, 204));
        btnXoa.setText("Xóa");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });

        cbKieuDang.setBackground(new java.awt.Color(255, 255, 102));
        cbKieuDang.setForeground(new java.awt.Color(0, 102, 255));
        cbKieuDang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbKieuDang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbKieuDangActionPerformed(evt);
            }
        });

        rbDANG.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        rbDANG.setForeground(new java.awt.Color(51, 102, 255));
        rbDANG.setText("Đang bán");
        rbDANG.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbDANGActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 51, 255));
        jLabel5.setText("Tìm kiếm");

        jPanel3.setBackground(new java.awt.Color(255, 153, 51));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 114, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 445, Short.MAX_VALUE)
        );

        txtTimKiem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTimKiemKeyReleased(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(51, 102, 255));
        jLabel6.setText("Trạng thái:");

        tblSanPham1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Mã sản phẩm", "Tên sản phẩm", "Chất liệu", "Kiểu dáng", "Trạng thái"
            }
        ));
        tblSanPham1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        tblSanPham1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSanPham1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblSanPham1);

        btnLamMoiSP.setBackground(new java.awt.Color(102, 255, 204));
        btnLamMoiSP.setText("Lam Moi");
        btnLamMoiSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiSPActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel2)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(46, 46, 46)
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addComponent(cbChatLieu, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel8)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(cbKieuDang, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(btnThem3, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(btnLamMoiSP, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtMA)
                                            .addComponent(txtTEN))
                                        .addGap(95, 95, 95)
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(btnSua, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(btnXoa, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(91, 91, 91))))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(34, 34, 34)
                                .addComponent(rbDANG)
                                .addGap(73, 73, 73)
                                .addComponent(rbNGUNG))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel4)
                                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtMA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5))
                                .addGap(7, 7, 7)
                                .addComponent(btnThem3)
                                .addGap(18, 18, 18)
                                .addComponent(btnSua)))
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel3)
                                    .addComponent(txtTEN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel8)
                                    .addComponent(cbChatLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbKieuDang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(26, 26, 26)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel6)
                                    .addComponent(rbDANG)
                                    .addComponent(rbNGUNG)))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addComponent(btnXoa)
                                .addGap(18, 18, 18)
                                .addComponent(btnLamMoiSP)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jTabbedPane1.addTab("Sản phẩm", jPanel5);

        jPanel1.setBackground(new java.awt.Color(255, 153, 102));
        jPanel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel1MouseClicked(evt);
            }
        });

        jPanel7.setBackground(new java.awt.Color(153, 255, 204));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 102, 102));
        jLabel9.setText("Mã Chất Liệu");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 51, 51));
        jLabel10.setText("Tên Chất Liệu");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addComponent(txtTENCHATLIEU, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(txtMACHATLIEU, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtMACHATLIEU, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTENCHATLIEU, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        btnTHEMCHAT.setBackground(new java.awt.Color(102, 255, 102));
        btnTHEMCHAT.setForeground(new java.awt.Color(51, 51, 255));
        btnTHEMCHAT.setText("Thêm");
        btnTHEMCHAT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTHEMCHATActionPerformed(evt);
            }
        });

        btnSUACHAT.setBackground(new java.awt.Color(255, 255, 0));
        btnSUACHAT.setForeground(new java.awt.Color(255, 153, 51));
        btnSUACHAT.setText("Sửa");
        btnSUACHAT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSUACHATActionPerformed(evt);
            }
        });

        btnXOACHAT.setBackground(new java.awt.Color(255, 0, 0));
        btnXOACHAT.setText("Xoá");
        btnXOACHAT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXOACHATActionPerformed(evt);
            }
        });

        btnLAMMOICHAT.setText("Làm mới");
        btnLAMMOICHAT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLAMMOICHATActionPerformed(evt);
            }
        });

        tblCHATLIEU.setBackground(new java.awt.Color(204, 255, 153));
        tblCHATLIEU.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Mã Chất Liệu", "Tên Chất Liệu"
            }
        ));
        tblCHATLIEU.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCHATLIEUMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tblCHATLIEU);

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(51, 51, 255));
        jLabel13.setText("Tìm kiếm");

        txtTimKiemCHAT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemCHATActionPerformed(evt);
            }
        });
        txtTimKiemCHAT.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTimKiemCHATKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTimKiemCHAT, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnTHEMCHAT)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSUACHAT)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnXOACHAT)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnLAMMOICHAT)))
                .addContainerGap(50, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(txtTimKiemCHAT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(13, 13, 13)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 170, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSUACHAT)
                    .addComponent(btnTHEMCHAT)
                    .addComponent(btnXOACHAT)
                    .addComponent(btnLAMMOICHAT))
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Chất liệu", jPanel4);

        jPanel8.setBackground(new java.awt.Color(255, 153, 51));

        tblKIEUDANG.setBackground(new java.awt.Color(255, 204, 204));
        tblKIEUDANG.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Mã Kiểu Dáng", "Tên Kiểu Dáng"
            }
        ));
        tblKIEUDANG.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKIEUDANGMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(tblKIEUDANG);

        btnTHEMKIEUDANG.setBackground(new java.awt.Color(102, 255, 102));
        btnTHEMKIEUDANG.setForeground(new java.awt.Color(51, 51, 255));
        btnTHEMKIEUDANG.setText("Thêm");
        btnTHEMKIEUDANG.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTHEMKIEUDANGActionPerformed(evt);
            }
        });

        btnSUAKIEUDANG.setBackground(new java.awt.Color(255, 255, 0));
        btnSUAKIEUDANG.setForeground(new java.awt.Color(255, 153, 51));
        btnSUAKIEUDANG.setText("Sửa");
        btnSUAKIEUDANG.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSUAKIEUDANGActionPerformed(evt);
            }
        });

        btnXOAKIEUDANG.setBackground(new java.awt.Color(255, 0, 0));
        btnXOAKIEUDANG.setText("Xoá");
        btnXOAKIEUDANG.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXOAKIEUDANGActionPerformed(evt);
            }
        });

        btnLAMMOI.setText("Làm mới");
        btnLAMMOI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLAMMOIActionPerformed(evt);
            }
        });

        jPanel9.setBackground(new java.awt.Color(153, 255, 204));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 102, 102));
        jLabel11.setText("Mã Kiểu Dáng");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 51, 51));
        jLabel12.setText("Tên Kiểu Dáng");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(txtTENKIEUDANG, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12)
                    .addComponent(txtMAKIEUDANG, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtMAKIEUDANG, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTENKIEUDANG, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        txtTIMKIEMKIEUDANG.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTIMKIEMKIEUDANGActionPerformed(evt);
            }
        });

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Tìm kiếm");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(jLabel14)
                                .addGap(27, 27, 27)
                                .addComponent(txtTIMKIEMKIEUDANG, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnTHEMKIEUDANG)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSUAKIEUDANG)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnXOAKIEUDANG)
                        .addGap(18, 18, 18)
                        .addComponent(btnLAMMOI)))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtTIMKIEMKIEUDANG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 214, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLAMMOI)
                    .addComponent(btnXOAKIEUDANG)
                    .addComponent(btnSUAKIEUDANG)
                    .addComponent(btnTHEMKIEUDANG))
                .addGap(43, 43, 43))
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Kiểu dáng", jPanel6);

        jPanel11.setBackground(new java.awt.Color(255, 153, 51));

        tblMauSac.setBackground(new java.awt.Color(255, 204, 204));
        tblMauSac.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Mã màu sắc", "Tên màu sắc"
            }
        ));
        tblMauSac.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMauSacMouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(tblMauSac);

        btnThemMauSac.setBackground(new java.awt.Color(102, 255, 102));
        btnThemMauSac.setForeground(new java.awt.Color(51, 51, 255));
        btnThemMauSac.setText("Thêm");
        btnThemMauSac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemMauSacActionPerformed(evt);
            }
        });

        btnSuaMauSac.setBackground(new java.awt.Color(255, 255, 0));
        btnSuaMauSac.setForeground(new java.awt.Color(255, 153, 51));
        btnSuaMauSac.setText("Sửa");
        btnSuaMauSac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaMauSacActionPerformed(evt);
            }
        });

        btnXoaMauSac.setBackground(new java.awt.Color(255, 0, 0));
        btnXoaMauSac.setText("Xoá");
        btnXoaMauSac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaMauSacActionPerformed(evt);
            }
        });

        btnLamMoiMauSac.setText("Làm mới");
        btnLamMoiMauSac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiMauSacActionPerformed(evt);
            }
        });

        jPanel12.setBackground(new java.awt.Color(153, 255, 204));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 102, 102));
        jLabel15.setText("Mã màu sắc");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 51, 51));
        jLabel16.setText("Tên màu sắc");

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel15)
                    .addComponent(txtTenMauXac, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16)
                    .addComponent(txtMaMauSac, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtMaMauSac, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTenMauXac, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        txtTimKiemMauSac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemMauSacActionPerformed(evt);
            }
        });

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Tìm kiếm");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addComponent(jLabel17)
                                .addGap(27, 27, 27)
                                .addComponent(txtTimKiemMauSac, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnThemMauSac)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSuaMauSac)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnXoaMauSac)
                        .addGap(18, 18, 18)
                        .addComponent(btnLamMoiMauSac)))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtTimKiemMauSac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 214, Short.MAX_VALUE)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLamMoiMauSac)
                    .addComponent(btnXoaMauSac)
                    .addComponent(btnSuaMauSac)
                    .addComponent(btnThemMauSac))
                .addGap(43, 43, 43))
        );

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel11, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Màu Sắc", jPanel10);

        jPanel14.setBackground(new java.awt.Color(255, 153, 51));

        tblKichThuoc.setBackground(new java.awt.Color(255, 204, 204));
        tblKichThuoc.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Mã kích thước", "Tên kích thước"
            }
        ));
        tblKichThuoc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKichThuocMouseClicked(evt);
            }
        });
        jScrollPane6.setViewportView(tblKichThuoc);

        btnThemKichThuoc.setBackground(new java.awt.Color(102, 255, 102));
        btnThemKichThuoc.setForeground(new java.awt.Color(51, 51, 255));
        btnThemKichThuoc.setText("Thêm");
        btnThemKichThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemKichThuocActionPerformed(evt);
            }
        });

        btnSuaKichThuoc.setBackground(new java.awt.Color(255, 255, 0));
        btnSuaKichThuoc.setForeground(new java.awt.Color(255, 153, 51));
        btnSuaKichThuoc.setText("Sửa");
        btnSuaKichThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaKichThuocActionPerformed(evt);
            }
        });

        btnXoaKichThuoc.setBackground(new java.awt.Color(255, 0, 0));
        btnXoaKichThuoc.setText("Xoá");
        btnXoaKichThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaKichThuocActionPerformed(evt);
            }
        });

        btnLamMoiKichThuoc.setText("Làm mới");
        btnLamMoiKichThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLamMoiKichThuocActionPerformed(evt);
            }
        });

        jPanel15.setBackground(new java.awt.Color(153, 255, 204));

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 102, 102));
        jLabel18.setText("Mã kích thước");

        txtTenKichThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTenKichThuocActionPerformed(evt);
            }
        });

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 51, 51));
        jLabel19.setText("Tên kích thước");

        txtMaKichThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMaKichThuocActionPerformed(evt);
            }
        });
        txtMaKichThuoc.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtMaKichThuocKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel18)
                    .addComponent(txtTenKichThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel19)
                    .addComponent(txtMaKichThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtMaKichThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTenKichThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        txtTimKiemMauSac1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemMauSac1ActionPerformed(evt);
            }
        });

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("Tìm kiếm");

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel14Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel14Layout.createSequentialGroup()
                                .addComponent(jLabel20)
                                .addGap(27, 27, 27)
                                .addComponent(txtTimKiemMauSac1, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel14Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnThemKichThuoc)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSuaKichThuoc)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnXoaKichThuoc)
                        .addGap(18, 18, 18)
                        .addComponent(btnLamMoiKichThuoc)))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel14Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel14Layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtTimKiemMauSac1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 214, Short.MAX_VALUE)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLamMoiKichThuoc)
                    .addComponent(btnXoaKichThuoc)
                    .addComponent(btnSuaKichThuoc)
                    .addComponent(btnThemKichThuoc))
                .addGap(43, 43, 43))
        );

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel14, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addComponent(jPanel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Kích thước", jPanel13);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 744, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 489, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(43, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtTIMKIEMKIEUDANGActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTIMKIEMKIEUDANGActionPerformed
        timKiemKieuDang();
    }//GEN-LAST:event_txtTIMKIEMKIEUDANGActionPerformed

    private void btnLAMMOIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLAMMOIActionPerformed
        lamMoiKieuDang();
    }//GEN-LAST:event_btnLAMMOIActionPerformed

    private void btnXOAKIEUDANGActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXOAKIEUDANGActionPerformed
      if (selectedKieuDangId == -1) {
            JOptionPane.showMessageDialog(this, "Chọn kiểu dáng cần xoá");
            return;
        }
        int ask = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xoá kiểu dáng này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            kdr.delete(selectedKieuDangId);
            loadData();
            clearFormKieuDang();
            JOptionPane.showMessageDialog(this, "Xoá kiểu dáng thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi xoá kiểu dáng: " + e.getMessage());
        }
    }//GEN-LAST:event_btnXOAKIEUDANGActionPerformed

    private void btnSUAKIEUDANGActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSUAKIEUDANGActionPerformed
    if (selectedKieuDangId == -1) {
            JOptionPane.showMessageDialog(this, "Chọn kiểu dáng cần sửa");
            return;
        }
        if (!validateKieuDang(true)) return;

        int ask = JOptionPane.showConfirmDialog(this, "Bạn muốn sửa kiểu dáng này?");
        if (ask != JOptionPane.YES_OPTION) return;

        KieuDang k = new KieuDang();
        k.setId(selectedKieuDangId);
        k.setMa_kieu_dang(txtMAKIEUDANG.getText().trim());
        k.setTen_kieu_dang(txtTENKIEUDANG.getText().trim());
        k.setTrang_thai(true);

        kdr.update(k);
        loadData();
        lamMoiKieuDang();
        JOptionPane.showMessageDialog(this, "Sửa kiểu dáng thành công");
    }//GEN-LAST:event_btnSUAKIEUDANGActionPerformed

    private void btnTHEMKIEUDANGActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTHEMKIEUDANGActionPerformed
       if (!validateKieuDang(false)) return;

        int ask = JOptionPane.showConfirmDialog(this, "Bạn muốn thêm kiểu dáng này?");
        if (ask != JOptionPane.YES_OPTION) return;

        KieuDang k = new KieuDang();
        k.setMa_kieu_dang(txtMAKIEUDANG.getText().trim());
        k.setTen_kieu_dang(txtTENKIEUDANG.getText().trim());
        k.setTrang_thai(true);

        kdr.add(k);
        loadData();
        lamMoiKieuDang();
        JOptionPane.showMessageDialog(this, "Thêm kiểu dáng thành công");
    }//GEN-LAST:event_btnTHEMKIEUDANGActionPerformed

    private void tblKIEUDANGMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKIEUDANGMouseClicked
        int viewRow = tblKIEUDANG.getSelectedRow();
        if (viewRow < 0) return;

        int modelRow = tblKIEUDANG.convertRowIndexToModel(viewRow);
        fillFormKieuDang(dsKieuDang.get(modelRow));
    }//GEN-LAST:event_tblKIEUDANGMouseClicked

    private void jPanel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel1MouseClicked

    private void txtTimKiemCHATKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTimKiemCHATKeyReleased
       TableRowSorter<DefaultTableModel> trs = new TableRowSorter<>(dtmChatLieu);
        tblCHATLIEU.setRowSorter(trs);
        applyTableSearchFilter(trs, txtTimKiemCHAT.getText());
    }//GEN-LAST:event_txtTimKiemCHATKeyReleased

    private void txtTimKiemCHATActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemCHATActionPerformed
       TableRowSorter<DefaultTableModel> trs = new TableRowSorter<>(dtmChatLieu);
        tblCHATLIEU.setRowSorter(trs);
        applyTableSearchFilter(trs, txtTimKiemCHAT.getText());
    }//GEN-LAST:event_txtTimKiemCHATActionPerformed

    private void tblCHATLIEUMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCHATLIEUMouseClicked
       int viewRow = tblCHATLIEU.getSelectedRow();
        if (viewRow < 0) return;

        int modelRow = tblCHATLIEU.convertRowIndexToModel(viewRow);
        fillFormChatLieu(dsChatLieu.get(modelRow));
    }//GEN-LAST:event_tblCHATLIEUMouseClicked

    private void btnLAMMOICHATActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLAMMOICHATActionPerformed
        clearFormChatLieu();
    }//GEN-LAST:event_btnLAMMOICHATActionPerformed

    private void btnXOACHATActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXOACHATActionPerformed
       if (selectedChatLieuId == -1) {
            JOptionPane.showMessageDialog(this, "Chọn chất liệu cần xoá");
            return;
        }

        int ask = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xoá chất liệu này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            clr.delete(selectedChatLieuId);
            loadData();
            clearFormChatLieu();
            JOptionPane.showMessageDialog(this, "Xoá chất liệu thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi xoá chất liệu: " + e.getMessage());
        }
    }//GEN-LAST:event_btnXOACHATActionPerformed

    private void btnSUACHATActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSUACHATActionPerformed
       if (selectedChatLieuId == -1) {
            JOptionPane.showMessageDialog(this, "Chọn chất liệu cần sửa");
            return;
        }
        if (!validateChatLieu(true)) return;

        int ask = JOptionPane.showConfirmDialog(this, "Bạn muốn sửa chất liệu này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            ChatLieu c = new ChatLieu();
            c.setId(selectedChatLieuId);
            c.setMa_chat_lieu(txtMACHATLIEU.getText().trim());
            c.setTen_chat_lieu(txtTENCHATLIEU.getText().trim());
            c.setTrang_thai(true);

            clr.update(c);
            loadData();
            clearFormChatLieu();
            JOptionPane.showMessageDialog(this, "Sửa chất liệu thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi sửa chất liệu: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSUACHATActionPerformed

    private void btnTHEMCHATActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTHEMCHATActionPerformed
       if (!validateChatLieu(false)) return;

        int ask = JOptionPane.showConfirmDialog(this, "Bạn muốn thêm chất liệu này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            ChatLieu c = new ChatLieu();
            c.setMa_chat_lieu(txtMACHATLIEU.getText().trim());
            c.setTen_chat_lieu(txtTENCHATLIEU.getText().trim());
            c.setTrang_thai(true);

            clr.add(c);
            loadData();
            clearFormChatLieu();
            JOptionPane.showMessageDialog(this, "Thêm chất liệu thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm chất liệu: " + e.getMessage());
        }
    }//GEN-LAST:event_btnTHEMCHATActionPerformed

    private void btnLamMoiSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiSPActionPerformed
        // TODO add your handling code here:
        clearFormSanPham();
    }//GEN-LAST:event_btnLamMoiSPActionPerformed

    private void tblSanPham1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSanPham1MouseClicked
    // 1. Lấy dòng đang click (ổn định hơn khi click đúp)
        int viewRow = tblSanPham1.rowAtPoint(evt.getPoint());
        if (viewRow < 0) return;

        // 2. Chuyển đổi index và lấy ra đối tượng Sản Phẩm (Code cũ của bạn)
        int modelRow = tblSanPham1.convertRowIndexToModel(viewRow);
        SanPham spDuocChon = dsSanPham.get(modelRow); 

        // 3. Đổ dữ liệu lên form CRUD màn Sản Phẩm (Click 1 hay 2 phát đều làm cái này)
        fillFormSanPham(spDuocChon); 

        // ==========================================
        // 4. BẪY CLICK ĐÚP: Chuyển Tab và truyền dữ liệu
        // ==========================================
        if (evt.getClickCount() >= 2 && javax.swing.SwingUtilities.isLeftMouseButton(evt)) {
            handleSanPhamDoubleClick(evt);
            return;
    }
    }//GEN-LAST:event_tblSanPham1MouseClicked

    private void txtTimKiemKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTimKiemKeyReleased
      TableRowSorter<DefaultTableModel> trs = new TableRowSorter<>(dtmSanPham);
        tblSanPham1.setRowSorter(trs);
        applyTableSearchFilter(trs, txtTimKiem.getText());
    }//GEN-LAST:event_txtTimKiemKeyReleased

    private void rbDANGActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbDANGActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rbDANGActionPerformed

    private void cbKieuDangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbKieuDangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbKieuDangActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
      if (txtID.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn sản phẩm cần xoá");
            return;
        }

        int ask = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xoá sản phẩm này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            spr.delete(Integer.parseInt(txtID.getText().trim()));
            loadData();
            clearFormSanPham();
            JOptionPane.showMessageDialog(this, "Xoá sản phẩm thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi xoá sản phẩm: " + e.getMessage());
        }
     }

        private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {
            clearFormSanPham();
    }//GEN-LAST:event_btnXoaActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        if (txtID.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chọn sản phẩm cần sửa");
            return;
        }
        if (!validateSanPham(true)) return;

        int ask = JOptionPane.showConfirmDialog(this, "Bạn muốn sửa sản phẩm này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            SanPham s = new SanPham();
            s.setId(Integer.parseInt(txtID.getText().trim()));
            s.setMa_san_pham(txtMA.getText().trim());
            s.setTen_san_pham(txtTEN.getText().trim());
            s.setId_chat_lieu(getSelectedChatLieuId());
            s.setId_kieu_dang(getSelectedKieuDangId());
            s.setTrang_thai(rbDANG.isSelected());

            spr.update(s);
            loadData();
            clearFormSanPham();
            JOptionPane.showMessageDialog(this, "Sửa sản phẩm thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi sửa sản phẩm: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnThem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThem3ActionPerformed
if (!validateSanPham(false)) return;
        int ask = JOptionPane.showConfirmDialog(this, "Bạn muốn thêm sản phẩm này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            SanPham s = new SanPham();
            s.setMa_san_pham(txtMA.getText().trim());
            s.setTen_san_pham(txtTEN.getText().trim());
            s.setId_chat_lieu(getSelectedChatLieuId());
            s.setId_kieu_dang(getSelectedKieuDangId());
            s.setTrang_thai(rbDANG.isSelected());

            spr.add(s);
            loadData();
            clearFormSanPham();
            JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm sản phẩm: " + e.getMessage());
        }
    }//GEN-LAST:event_btnThem3ActionPerformed

    private void tblMauSacMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMauSacMouseClicked
    int viewRow = tblMauSac.getSelectedRow();
        if (viewRow < 0) return;

        int modelRow = tblMauSac.convertRowIndexToModel(viewRow);
        fillFormMauSac(dsMauSac.get(modelRow));
    }//GEN-LAST:event_tblMauSacMouseClicked

    private void btnThemMauSacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemMauSacActionPerformed
     if (!validateMauSac(false)) return;

        int ask = JOptionPane.showConfirmDialog(this, "Bạn muốn thêm màu sắc này?");
        if (ask != JOptionPane.YES_OPTION) return;

        MauSac ms = new MauSac();
        ms.setMa_mau_sac(txtMaMauSac.getText().trim());
        ms.setTen_mau_sac(txtTenMauXac.getText().trim());
        ms.setTrang_thai(true);

        msr.add(ms);
        loadData();
        clearFormMauSac();
        JOptionPane.showMessageDialog(this, "Thêm màu sắc thành công");
    }//GEN-LAST:event_btnThemMauSacActionPerformed

    private void btnSuaMauSacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaMauSacActionPerformed
       if (selectedMauSacId == -1) {
            JOptionPane.showMessageDialog(this, "Chọn màu sắc cần sửa");
            return;
        }
        if (!validateMauSac(true)) return;

        int ask = JOptionPane.showConfirmDialog(this, "Bạn muốn sửa màu sắc này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            MauSac ms = new MauSac();
            ms.setId(selectedMauSacId);
            ms.setMa_mau_sac(txtMaMauSac.getText().trim());
            ms.setTen_mau_sac(txtTenMauXac.getText().trim());
            ms.setTrang_thai(true);

            msr.update(ms);
            loadData();
            clearFormMauSac();
            JOptionPane.showMessageDialog(this, "Sửa màu sắc thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi sửa màu sắc: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSuaMauSacActionPerformed

    private void btnXoaMauSacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaMauSacActionPerformed
        if (selectedMauSacId == -1) {
            JOptionPane.showMessageDialog(this, "Chọn màu sắc cần xoá");
            return;
        }

        int ask = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xoá màu sắc này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            msr.delete(selectedMauSacId);
            loadData();
            clearFormMauSac();
            JOptionPane.showMessageDialog(this, "Xoá màu sắc thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi xoá màu sắc: " + e.getMessage());
        }
    }//GEN-LAST:event_btnXoaMauSacActionPerformed

    private void btnLamMoiMauSacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiMauSacActionPerformed
        // TODO add your handling code here:
         clearFormMauSac();
    }//GEN-LAST:event_btnLamMoiMauSacActionPerformed

    private void txtTimKiemMauSacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemMauSacActionPerformed
        // TODO add your handling code here:
            timKiemMauSac();
    }//GEN-LAST:event_txtTimKiemMauSacActionPerformed

    private void tblKichThuocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKichThuocMouseClicked
        // TODO add your handling code here:
    int viewRow = tblKichThuoc.getSelectedRow();
        if (viewRow < 0) return;

        int modelRow = tblKichThuoc.convertRowIndexToModel(viewRow);
        fillFormKichThuoc(dsKichThuoc.get(modelRow));
    }//GEN-LAST:event_tblKichThuocMouseClicked

    private void btnThemKichThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemKichThuocActionPerformed
    if (!validateKichThuoc(false)) return;

        int ask = JOptionPane.showConfirmDialog(this, "Bạn muốn thêm kích thước này?");
        if (ask != JOptionPane.YES_OPTION) return;

        KichThuoc kt = new KichThuoc();
        kt.setMa_kich_thuoc(txtMaKichThuoc.getText().trim());
        kt.setTen_kich_thuoc(txtTenKichThuoc.getText().trim());
        kt.setTrang_thai(true);

        ktr.add(kt);
        loadData();
        clearFormKichThuoc();
        JOptionPane.showMessageDialog(this, "Thêm kích thước thành công");
    }//GEN-LAST:event_btnThemKichThuocActionPerformed

    private void btnSuaKichThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaKichThuocActionPerformed
        // TODO add your handling code here:
         if (selectedKichThuocId == -1) {
            JOptionPane.showMessageDialog(this, "Chọn kích thước cần sửa");
            return;
        }
        if (!validateKichThuoc(true)) return;

        int ask = JOptionPane.showConfirmDialog(this, "Bạn muốn sửa kích thước này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            KichThuoc kt = new KichThuoc();
            kt.setId(selectedKichThuocId);
            kt.setMa_kich_thuoc(txtMaKichThuoc.getText().trim());
            kt.setTen_kich_thuoc(txtTenKichThuoc.getText().trim());
            kt.setTrang_thai(true);

            ktr.update(kt);
            loadData();
            clearFormKichThuoc();
            JOptionPane.showMessageDialog(this, "Sửa kích thước thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi sửa kích thước: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSuaKichThuocActionPerformed

    private void btnXoaKichThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaKichThuocActionPerformed
        // TODO add your handling code here:
      if (selectedKichThuocId == -1) {
            JOptionPane.showMessageDialog(this, "Chọn kích thước cần xoá");
            return;
        }

        int ask = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xoá kích thước này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            ktr.delete(selectedKichThuocId);
            loadData();
            clearFormKichThuoc();
            JOptionPane.showMessageDialog(this, "Xoá kích thước thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi xoá kích thước: " + e.getMessage());
        }
    }//GEN-LAST:event_btnXoaKichThuocActionPerformed

    private void btnLamMoiKichThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiKichThuocActionPerformed
        // TODO add your handling code here:
        clearFormKichThuoc();
    }//GEN-LAST:event_btnLamMoiKichThuocActionPerformed

    private void txtTimKiemMauSac1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemMauSac1ActionPerformed
        // TODO add your handling code here:
         timKiemKichThuoc();
    }//GEN-LAST:event_txtTimKiemMauSac1ActionPerformed

    private void txtMaKichThuocKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtMaKichThuocKeyTyped
        // TODO add your handling code here:

    }//GEN-LAST:event_txtMaKichThuocKeyTyped

    private void btnThemSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemSPCTActionPerformed
      if (!validateSPCT()) return;

        int ask = JOptionPane.showConfirmDialog(this, "Bạn muốn thêm sản phẩm chi tiết này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            SanPhamChiTiet x = new SanPhamChiTiet();
            x.setId_san_pham(getSelectedSanPhamIdSPCT());
            x.setId_chat_lieu(getSelectedChatLieuIdSPCT());
            x.setId_kieu_dang(getSelectedKieuDangIdSPCT());
            x.setId_mau_sac(getSelectedMauSacIdSPCT());
            x.setId_kich_thuoc(getSelectedKichThuocIdSPCT());
            
            x.setMa_spct(txtMaSPCT.getText().trim()); // Lấy mã chuẩn
            
            x.setDon_gia(Double.parseDouble(txtDonGiaSPCT.getText().trim()));
            x.setSo_luong(Integer.parseInt(txtSoLuongSPCT.getText().trim()));
            x.setTrang_thai(rdoConHangSPCT.isSelected());

            spctr.add(x);
            loadData();
            clearFormSPCT();
            JOptionPane.showMessageDialog(this, "Thêm SPCT thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm SPCT: " + e.getMessage());
        }
    }//GEN-LAST:event_btnThemSPCTActionPerformed

    private void btnSuaSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaSPCTActionPerformed
     if (selectedSPCTId == -1) {
            JOptionPane.showMessageDialog(this, "Chọn SPCT cần sửa");
            return;
        }

        if (!validateSPCT()) return;

        int ask = JOptionPane.showConfirmDialog(this, "Bạn muốn sửa sản phẩm chi tiết này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            SanPhamChiTiet x = new SanPhamChiTiet();
            x.setId(selectedSPCTId);
            x.setId_san_pham(getSelectedSanPhamIdSPCT());
            x.setId_chat_lieu(getSelectedChatLieuIdSPCT());
            x.setId_kieu_dang(getSelectedKieuDangIdSPCT());
            x.setId_mau_sac(getSelectedMauSacIdSPCT());
            x.setId_kich_thuoc(getSelectedKichThuocIdSPCT());
            
            x.setMa_spct(txtMaSPCT.getText().trim()); // Lấy mã chuẩn
            
            x.setDon_gia(Double.parseDouble(txtDonGiaSPCT.getText().trim()));
            x.setSo_luong(Integer.parseInt(txtSoLuongSPCT.getText().trim()));
            x.setTrang_thai(rdoConHangSPCT.isSelected());

            spctr.update(x);
            loadData();
            clearFormSPCT();
            JOptionPane.showMessageDialog(this, "Sửa SPCT thành công");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi sửa SPCT: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSuaSPCTActionPerformed

    private void btnXoaSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaSPCTActionPerformed
        // TODO add your handling code here:
        if (selectedSPCTId == -1) {
            JOptionPane.showMessageDialog(this, "Chọn SPCT cần xoá");
            return;
        }

        int ask = JOptionPane.showConfirmDialog(this, "Sản phẩm chi tiết sẽ chuyển sang Ngừng bán. Xác nhận?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (ask != JOptionPane.YES_OPTION) return;

        try {
            SanPhamChiTiet x = spctr.getOne(selectedSPCTId);
            if (x == null) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy SPCT cần cập nhật trạng thái");
                return;
            }
            x.setTrang_thai(false);
            spctr.update(x);
            loadData();
            clearFormSPCT();
            JOptionPane.showMessageDialog(this, "Đã chuyển SPCT sang Ngừng bán");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi cập nhật trạng thái SPCT: " + e.getMessage());
        }
    }//GEN-LAST:event_btnXoaSPCTActionPerformed

    private void rdoConHangSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoConHangSPCTActionPerformed
        applySPCTStatusFilter();
    }//GEN-LAST:event_rdoConHangSPCTActionPerformed

    private void txtTimKiemSPCTKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTimKiemSPCTKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTimKiemSPCTKeyReleased

    private void tblSanPhamChiTietMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSanPhamChiTietMouseClicked
        // TODO add your handling code here:
  int viewRow = tblSanPhamChiTiet.getSelectedRow();
        if (viewRow < 0) return;

        int modelRow = tblSanPhamChiTiet.convertRowIndexToModel(viewRow);
        fillFormSPCT(dsSPCT.get(modelRow));
    }//GEN-LAST:event_tblSanPhamChiTietMouseClicked

    private void btnLamMoiSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiSPCTActionPerformed
        // TODO add your handling code here:
      loadData();
      clearFormSPCT();
    }//GEN-LAST:event_btnLamMoiSPCTActionPerformed

    private void txtIdSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdSPCTActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdSPCTActionPerformed

    private void cboMauSacSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboMauSacSPCTActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboMauSacSPCTActionPerformed

    private void cboKichThuocSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboKichThuocSPCTActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboKichThuocSPCTActionPerformed

    private void txtTimKiemSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemSPCTActionPerformed
        // TODO add your handling code here:
   
    }//GEN-LAST:event_txtTimKiemSPCTActionPerformed

    private void cboSanPhamSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboSanPhamSPCTActionPerformed
        if (syncingSPCTCombos) {
            return;
        }
        int index = cboSanPhamSPCT.getSelectedIndex();
        if (index >= 0 && index < dsSanPham.size()) {
            SanPham sp = dsSanPham.get(index);
            setSanPhamToSPCTForm(sp);
        }
    }//GEN-LAST:event_cboSanPhamSPCTActionPerformed

    private void txtMaSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaSPCTActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaSPCTActionPerformed

    private void txtSoLuongSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSoLuongSPCTActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSoLuongSPCTActionPerformed

    private void txtMaKichThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaKichThuocActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaKichThuocActionPerformed

    private void txtTenKichThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTenKichThuocActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTenKichThuocActionPerformed

    private void cbChatLieuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbChatLieuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbChatLieuActionPerformed

    private void cboMaSanPhamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboMaSanPhamActionPerformed
        if (syncingSPCTCombos) {
            return;
        }
        int index = cboMaSanPham.getSelectedIndex();
        if (index >= 0 && index < dsSanPham.size()) {
            SanPham sp = dsSanPham.get(index);
            setSanPhamToSPCTForm(sp);
        }
    }//GEN-LAST:event_cboMaSanPhamActionPerformed

    /**
     * Lọc bảng theo chuỗi tìm kiếm; rỗng = hiện tất cả. Dùng Pattern.quote để ký tự đặc biệt không làm vỡ regex.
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
            java.util.logging.Logger.getLogger(SanPhamJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SanPhamJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SanPhamJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SanPhamJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                SanPhamJDialog dialog = new SanPhamJDialog(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btnLAMMOI;
    private javax.swing.JButton btnLAMMOICHAT;
    private javax.swing.JButton btnLamMoiKichThuoc;
    private javax.swing.JButton btnLamMoiMauSac;
    private javax.swing.JButton btnLamMoiSP;
    private javax.swing.JButton btnLamMoiSPCT;
    private javax.swing.JButton btnSUACHAT;
    private javax.swing.JButton btnSUAKIEUDANG;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnSuaKichThuoc;
    private javax.swing.JButton btnSuaMauSac;
    private javax.swing.JButton btnSuaSPCT;
    private javax.swing.JButton btnTHEMCHAT;
    private javax.swing.JButton btnTHEMKIEUDANG;
    private javax.swing.JButton btnThem3;
    private javax.swing.JButton btnThemKichThuoc;
    private javax.swing.JButton btnThemMauSac;
    private javax.swing.JButton btnThemSPCT;
    private javax.swing.JButton btnXOACHAT;
    private javax.swing.JButton btnXOAKIEUDANG;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXoaKichThuoc;
    private javax.swing.JButton btnXoaMauSac;
    private javax.swing.JButton btnXoaSPCT;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cbChatLieu;
    private javax.swing.JComboBox<String> cbKieuDang;
    private javax.swing.JComboBox<String> cboKichThuocSPCT;
    private javax.swing.JComboBox<String> cboMaSanPham;
    private javax.swing.JComboBox<String> cboMauSacSPCT;
    private javax.swing.JComboBox<String> cboSanPhamSPCT;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JRadioButton rbDANG;
    private javax.swing.JRadioButton rbNGUNG;
    private javax.swing.JRadioButton rdoConHangSPCT;
    private javax.swing.JRadioButton rdoHetHangSPCT;
    private javax.swing.JTable tblCHATLIEU;
    private javax.swing.JTable tblKIEUDANG;
    private javax.swing.JTable tblKichThuoc;
    private javax.swing.JTable tblMauSac;
    private javax.swing.JTable tblSanPham;
    private javax.swing.JTable tblSanPham1;
    private javax.swing.JTable tblSanPhamChiTiet;
    private javax.swing.JTextField txtDonGiaSPCT;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtIdSPCT;
    private javax.swing.JTextField txtMA;
    private javax.swing.JTextField txtMACHATLIEU;
    private javax.swing.JTextField txtMAKIEUDANG;
    private javax.swing.JTextField txtMaKichThuoc;
    private javax.swing.JTextField txtMaMauSac;
    private javax.swing.JTextField txtMaSPCT;
    private javax.swing.JTextField txtSoLuongSPCT;
    private javax.swing.JTextField txtTEN;
    private javax.swing.JTextField txtTENCHATLIEU;
    private javax.swing.JTextField txtTENKIEUDANG;
    private javax.swing.JTextField txtTIMKIEMKIEUDANG;
    private javax.swing.JTextField txtTenKichThuoc;
    private javax.swing.JTextField txtTenMauXac;
    private javax.swing.JTextField txtTimKiem;
    private javax.swing.JTextField txtTimKiemCHAT;
    private javax.swing.JTextField txtTimKiemMauSac;
    private javax.swing.JTextField txtTimKiemMauSac1;
    private javax.swing.JTextField txtTimKiemSPCT;
    // End of variables declaration//GEN-END:variables
}
