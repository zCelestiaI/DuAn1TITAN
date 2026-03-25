package poly.cafe.repository;

public class KichThuoc {
    private int id;
    private String ma_kich_thuoc;
    private String ten_kich_thuoc;
    private boolean trang_thai;

    public KichThuoc() {
    }

    public KichThuoc(int id, String ma_kich_thuoc, String ten_kich_thuoc, boolean trang_thai) {
        this.id = id;
        this.ma_kich_thuoc = ma_kich_thuoc;
        this.ten_kich_thuoc = ten_kich_thuoc;
        this.trang_thai = trang_thai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMa_kich_thuoc() {
        return ma_kich_thuoc;
    }

    public void setMa_kich_thuoc(String ma_kich_thuoc) {
        this.ma_kich_thuoc = ma_kich_thuoc;
    }

    public String getTen_kich_thuoc() {
        return ten_kich_thuoc;
    }

    public void setTen_kich_thuoc(String ten_kich_thuoc) {
        this.ten_kich_thuoc = ten_kich_thuoc;
    }

    public boolean isTrang_thai() {
        return trang_thai;
    }

    public void setTrang_thai(boolean trang_thai) {
        this.trang_thai = trang_thai;
    }

    @Override
    public String toString() {
        return ten_kich_thuoc;
    }
}