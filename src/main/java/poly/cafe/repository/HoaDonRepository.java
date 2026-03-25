package poly.cafe.repository;

import java.sql.*;
import java.util.ArrayList;
import poly.cafe.entity.HoaDon;
import poly.cafe.util.DBConnect;

public class HoaDonRepository {

    public int getIdNhanVien(String maNV) {
        String sql = "SELECT id FROM Nhan_vien WHERE ma_nhan_vien = ?";
        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, maNV);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("id");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public int getIdKhachHang(String maKH) {
        String sql = "SELECT id FROM Khach_hang WHERE ma_khach_hang = ?";
        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, maKH);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("id");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public int getIdHTTT(String maHTTT) {
        String sql = "SELECT id FROM Hinh_thuc_thanh_toan WHERE ma_hinh_thuc_thanh_toan = ?";
        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, maHTTT);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("id");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public int getIdByMaHD(String maHD) {
        String sql = "SELECT id FROM Hoa_don WHERE ma_hoa_don = ?";
        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, maHD);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("id");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean add(HoaDon hd) {

        int idNV = getIdNhanVien(hd.getMaNhanVien());
        int idKH = getIdKhachHang(hd.getMaKhachHang());
        int idHTTT = getIdHTTT(hd.getMaHTTT());

        String sql = """
            INSERT INTO Hoa_don
            (id_nhan_vien, id_khach_hang, id_hinh_thuc_thanh_toan,
             ma_hoa_don, ngay_mua, tong_tien, tien_giam_gia, thanh_tien, trang_thai)
            VALUES (?, ?, ?, ?, ?, ?, 0, ?, 1)
        """;

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, idNV);
            ps.setInt(2, idKH);
            ps.setInt(3, idHTTT);
            ps.setString(4, hd.getMaHoaDon());
            ps.setTimestamp(5, new Timestamp(hd.getNgayTao().getTime()));
            ps.setDouble(6, hd.getTongTien());
            ps.setDouble(7, hd.getTongTien());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<HoaDon> getAll() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}