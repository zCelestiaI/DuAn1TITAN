package poly.cafe.entity;

public class MauSac {
    private int id;
    private String ma_mau_sac;
    private String ten_mau_sac;
    private boolean trang_thai;

    public MauSac() {
    }

    public MauSac(int id, String ma_mau_sac, String ten_mau_sac, boolean trang_thai) {
        this.id = id;
        this.ma_mau_sac = ma_mau_sac;
        this.ten_mau_sac = ten_mau_sac;
        this.trang_thai = trang_thai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMa_mau_sac() {
        return ma_mau_sac;
    }

    public void setMa_mau_sac(String ma_mau_sac) {
        this.ma_mau_sac = ma_mau_sac;
    }

    public String getTen_mau_sac() {
        return ten_mau_sac;
    }

    public void setTen_mau_sac(String ten_mau_sac) {
        this.ten_mau_sac = ten_mau_sac;
    }

    public boolean isTrang_thai() {
        return trang_thai;
    }

    public void setTrang_thai(boolean trang_thai) {
        this.trang_thai = trang_thai;
    }

    @Override
    public String toString() {
        return ten_mau_sac;
    }
}