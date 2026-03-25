package poly.cafe.repository;

import java.sql.*;
import java.util.ArrayList;
import poly.cafe.entity.KhachHang;
import poly.cafe.util.XJdbc;

public class KhachHangRepository {

    String SELECT_ALL = "SELECT id, ma_khach_hang, ten_khach_hang, so_dien_thoai, email, gioi_tinh, trang_thai FROM Khach_hang WHERE trang_thai = 1";

    String INSERT = "INSERT INTO Khach_hang(ma_khach_hang, ten_khach_hang, so_dien_thoai, email, gioi_tinh, trang_thai) VALUES (?,?,?,?,?,?)";
    String UPDATE = "UPDATE Khach_hang SET ten_khach_hang=?, so_dien_thoai=?, email=?, gioi_tinh=?, trang_thai=? WHERE ma_khach_hang=?";
   String DELETE = "UPDATE Khach_hang SET trang_thai = 0 WHERE ma_khach_hang=?";

    public ArrayList<KhachHang> getAll() {
        ArrayList<KhachHang> list = new ArrayList<>();
        try {
            ResultSet rs = XJdbc.executeQuery(SELECT_ALL);
            while (rs.next()) {
                KhachHang kh = new KhachHang();
                kh.setId(rs.getInt("id"));
                kh.setMaKhachHang(rs.getString("ma_khach_hang"));
                kh.setTenKhachHang(rs.getString("ten_khach_hang"));
                kh.setSoDienThoai(rs.getString("so_dien_thoai"));
                kh.setEmail(rs.getString("email"));
                kh.setGioiTinh(rs.getBoolean("gioi_tinh"));
               kh.setTrangThai(rs.getBoolean("trang_thai"));
                list.add(kh);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public int insert(KhachHang kh) {
        return XJdbc.executeUpdate(INSERT,
                kh.getMaKhachHang(),
                kh.getTenKhachHang(),
                kh.getSoDienThoai(),
                kh.getEmail(),
                kh.isGioiTinh(),
                kh.isTrangThai()
        );
    }

    public int update(KhachHang kh) {
    return XJdbc.executeUpdate(UPDATE,
            kh.getTenKhachHang(),
            kh.getSoDienThoai(),
            kh.getEmail(),
            kh.isGioiTinh(),
            kh.isTrangThai(),
            kh.getMaKhachHang()   // đúng chỗ
    );
}
    public int delete(String ma) {
        return XJdbc.executeUpdate(DELETE, ma);
    }
    public boolean existsByMa(String ma) {
    String sql = "SELECT COUNT(*) FROM Khach_hang WHERE ma_khach_hang = ?";
    try {
        ResultSet rs = XJdbc.executeQuery(sql, ma);
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}

public boolean existsByEmail(String email) {
    String sql = "SELECT COUNT(*) FROM Khach_hang WHERE email = ?";
    try {
        ResultSet rs = XJdbc.executeQuery(sql, email);
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}
public boolean existsBySDT(String sdt) {
    String sql = "SELECT COUNT(*) FROM Khach_hang WHERE so_dien_thoai = ?";
    try {
        ResultSet rs = XJdbc.executeQuery(sql, sdt);
        if (rs.next()) return rs.getInt(1) > 0;
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}
public boolean existsByEmailExcludeMa(String email, String ma) {
    String sql = "SELECT COUNT(*) FROM Khach_hang WHERE email = ? AND ma_khach_hang <> ?";
    try {
        ResultSet rs = XJdbc.executeQuery(sql, email, ma);
        if (rs.next()) return rs.getInt(1) > 0;
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}

public boolean existsBySDTExcludeMa(String sdt, String ma) {
    String sql = "SELECT COUNT(*) FROM Khach_hang WHERE so_dien_thoai = ? AND ma_khach_hang <> ?";
    try {
        ResultSet rs = XJdbc.executeQuery(sql, sdt, ma);
        if (rs.next()) return rs.getInt(1) > 0;
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}
public int restore(String ma) {
    String sql = "UPDATE Khach_hang SET trang_thai = 1 WHERE ma_khach_hang = ?";
    return XJdbc.executeUpdate(sql, ma);
}
public ArrayList<KhachHang> getDeleted() {
    ArrayList<KhachHang> list = new ArrayList<>();
    String sql = "SELECT * FROM Khach_hang WHERE trang_thai = 0";

    try {
        ResultSet rs = XJdbc.executeQuery(sql);
        while (rs.next()) {
            KhachHang kh = new KhachHang();
            kh.setId(rs.getInt("id"));
            kh.setMaKhachHang(rs.getString("ma_khach_hang"));
            kh.setTenKhachHang(rs.getString("ten_khach_hang"));
            kh.setSoDienThoai(rs.getString("so_dien_thoai"));
            kh.setEmail(rs.getString("email"));
            kh.setGioiTinh(rs.getBoolean("gioi_tinh"));
            kh.setTrangThai(rs.getBoolean("trang_thai"));
            list.add(kh);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
public int deletePermanently(String ma) {
    String sql = "DELETE FROM Khach_hang WHERE ma_khach_hang = ?";
    return XJdbc.executeUpdate(sql, ma);
}
}