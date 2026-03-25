package poly.cafe.entity;

import java.util.Date;

public class DotGiamGia {
    private String maDotGiamGia;
    private String tenDotGiamGia;
    private double phanTramGiam;
    private Date ngayBatDau;
    private Date ngayKetThuc;
    private boolean trangThai;

    public DotGiamGia() {
    }

    public String getMaDotGiamGia() {
        return maDotGiamGia;
    }

    public void setMaDotGiamGia(String maDotGiamGia) {
        this.maDotGiamGia = maDotGiamGia;
    }

    public String getTenDotGiamGia() {
        return tenDotGiamGia;
    }

    public void setTenDotGiamGia(String tenDotGiamGia) {
        this.tenDotGiamGia = tenDotGiamGia;
    }

    public double getPhanTramGiam() {
        return phanTramGiam;
    }

    public void setPhanTramGiam(double phanTramGiam) {
        this.phanTramGiam = phanTramGiam;
    }

    public Date getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(Date ngayBatDau) {
        this.ngayBatDau = ngayBatDau;
    }

    public Date getNgayKetThuc() {
        return ngayKetThuc;
    }

    public void setNgayKetThuc(Date ngayKetThuc) {
        this.ngayKetThuc = ngayKetThuc;
    }

    public boolean isTrangThai() {
        return trangThai;
    }

    public void setTrangThai(boolean trangThai) {
        this.trangThai = trangThai;
    }
}