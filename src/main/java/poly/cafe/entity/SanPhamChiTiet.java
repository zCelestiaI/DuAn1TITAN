package poly.cafe.entity;

public class SanPhamChiTiet {
    private String maSPCT;
    private String maSanPham;
    private String maMau;
    private String maSize;
    private String maChatLieu;
    private String maKieuDang;
    private int soLuong;
    private double giaNhap;
    private double giaBan;
    private String moTa;

    public SanPhamChiTiet() {
    }

    public SanPhamChiTiet(String maSPCT, String maSanPham, String maMau, String maSize,
                          String maChatLieu, String maKieuDang, int soLuong,
                          double giaNhap, double giaBan, String moTa) {
        this.maSPCT = maSPCT;
        this.maSanPham = maSanPham;
        this.maMau = maMau;
        this.maSize = maSize;
        this.maChatLieu = maChatLieu;
        this.maKieuDang = maKieuDang;
        this.soLuong = soLuong;
        this.giaNhap = giaNhap;
        this.giaBan = giaBan;
        this.moTa = moTa;
    }

    public String getMaSPCT() {
        return maSPCT;
    }

    public void setMaSPCT(String maSPCT) {
        this.maSPCT = maSPCT;
    }

    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getMaMau() {
        return maMau;
    }

    public void setMaMau(String maMau) {
        this.maMau = maMau;
    }

    public String getMaSize() {
        return maSize;
    }

    public void setMaSize(String maSize) {
        this.maSize = maSize;
    }

    public String getMaChatLieu() {
        return maChatLieu;
    }

    public void setMaChatLieu(String maChatLieu) {
        this.maChatLieu = maChatLieu;
    }

    public String getMaKieuDang() {
        return maKieuDang;
    }

    public void setMaKieuDang(String maKieuDang) {
        this.maKieuDang = maKieuDang;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getGiaNhap() {
        return giaNhap;
    }

    public void setGiaNhap(double giaNhap) {
        this.giaNhap = giaNhap;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        this.giaBan = giaBan;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
}