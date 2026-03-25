package poly.cafe.entity;

public class KieuDang {
    private int id;
    private String ma_kieu_dang;
    private String ten_kieu_dang;
    private boolean trang_thai;

    public KieuDang() {
    }

    public KieuDang(int id, String ma_kieu_dang, String ten_kieu_dang, boolean trang_thai) {
        this.id = id;
        this.ma_kieu_dang = ma_kieu_dang;
        this.ten_kieu_dang = ten_kieu_dang;
        this.trang_thai = trang_thai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMa_kieu_dang() {
        return ma_kieu_dang;
    }

    public void setMa_kieu_dang(String ma_kieu_dang) {
        this.ma_kieu_dang = ma_kieu_dang;
    }

    public String getTen_kieu_dang() {
        return ten_kieu_dang;
    }

    public void setTen_kieu_dang(String ten_kieu_dang) {
        this.ten_kieu_dang = ten_kieu_dang;
    }

    public boolean isTrang_thai() {
        return trang_thai;
    }

    public void setTrang_thai(boolean trang_thai) {
        this.trang_thai = trang_thai;
    }

    @Override
    public String toString() {
        return ten_kieu_dang;
    }
}