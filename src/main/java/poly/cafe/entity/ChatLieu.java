package poly.cafe.entity;

public class ChatLieu {
    private int id;
    private String ma_chat_lieu;
    private String ten_chat_lieu;
    private boolean trang_thai;

    public ChatLieu() {
    }

    public ChatLieu(int id, String ma_chat_lieu, String ten_chat_lieu, boolean trang_thai) {
        this.id = id;
        this.ma_chat_lieu = ma_chat_lieu;
        this.ten_chat_lieu = ten_chat_lieu;
        this.trang_thai = trang_thai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMa_chat_lieu() {
        return ma_chat_lieu;
    }

    public void setMa_chat_lieu(String ma_chat_lieu) {
        this.ma_chat_lieu = ma_chat_lieu;
    }

    public String getTen_chat_lieu() {
        return ten_chat_lieu;
    }

    public void setTen_chat_lieu(String ten_chat_lieu) {
        this.ten_chat_lieu = ten_chat_lieu;
    }

    public boolean isTrang_thai() {
        return trang_thai;
    }

    public void setTrang_thai(boolean trang_thai) {
        this.trang_thai = trang_thai;
    }

    @Override
    public String toString() {
        return ten_chat_lieu;
    }
}