package poly.cafe.entity;

public class SanPhamGiamGia {
    private String maSPGG;
    private String maDotGiamGia;
    private String maSPCT;
    private double giaTruocGiam;
    private double giaSauGiam;

    public SanPhamGiamGia() {
    }

    public SanPhamGiamGia(String maSPGG, String maDotGiamGia, String maSPCT, double giaTruocGiam, double giaSauGiam) {
        this.maSPGG = maSPGG;
        this.maDotGiamGia = maDotGiamGia;
        this.maSPCT = maSPCT;
        this.giaTruocGiam = giaTruocGiam;
        this.giaSauGiam = giaSauGiam;
    }

    public String getMaSPGG() {
        return maSPGG;
    }

    public void setMaSPGG(String maSPGG) {
        this.maSPGG = maSPGG;
    }

    public String getMaDotGiamGia() {
        return maDotGiamGia;
    }

    public void setMaDotGiamGia(String maDotGiamGia) {
        this.maDotGiamGia = maDotGiamGia;
    }

    public String getMaSPCT() {
        return maSPCT;
    }

    public void setMaSPCT(String maSPCT) {
        this.maSPCT = maSPCT;
    }

    public double getGiaTruocGiam() {
        return giaTruocGiam;
    }

    public void setGiaTruocGiam(double giaTruocGiam) {
        this.giaTruocGiam = giaTruocGiam;
    }

    public double getGiaSauGiam() {
        return giaSauGiam;
    }

    public void setGiaSauGiam(double giaSauGiam) {
        this.giaSauGiam = giaSauGiam;
    }
}