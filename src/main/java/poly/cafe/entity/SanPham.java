package poly.cafe;

public class SanPham {
    private int id;
    private int id_chat_lieu;
    private int id_kieu_dang;
    private String ma_san_pham;
    private String ten_san_pham;
    private boolean trang_thai;

    public SanPham() {
    }

    public SanPham(int id, int id_chat_lieu, int id_kieu_dang, String ma_san_pham, String ten_san_pham, boolean trang_thai) {
        this.id = id;
        this.id_chat_lieu = id_chat_lieu;
        this.id_kieu_dang = id_kieu_dang;
        this.ma_san_pham = ma_san_pham;
        this.ten_san_pham = ten_san_pham;
        this.trang_thai = trang_thai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_chat_lieu() {
        return id_chat_lieu;
    }

    public void setId_chat_lieu(int id_chat_lieu) {
        this.id_chat_lieu = id_chat_lieu;
    }

    public int getId_kieu_dang() {
        return id_kieu_dang;
    }

    public void setId_kieu_dang(int id_kieu_dang) {
        this.id_kieu_dang = id_kieu_dang;
    }

    public String getMa_san_pham() {
        return ma_san_pham;
    }

    public void setMa_san_pham(String ma_san_pham) {
        this.ma_san_pham = ma_san_pham;
    }

    public String getTen_san_pham() {
        return ten_san_pham;
    }

    public void setTen_san_pham(String ten_san_pham) {
        this.ten_san_pham = ten_san_pham;
    }

    public boolean isTrang_thai() {
        return trang_thai;
    }

    public void setTrang_thai(boolean trang_thai) {
        this.trang_thai = trang_thai;
    }

    @Override
    public String toString() {
        return "SanPham{" +
                "id=" + id +
                ", id_chat_lieu=" + id_chat_lieu +
                ", id_kieu_dang=" + id_kieu_dang +
                ", ma_san_pham='" + ma_san_pham + '\'' +
                ", ten_san_pham='" + ten_san_pham + '\'' +
                ", trang_thai=" + trang_thai +
                '}';
    }
}