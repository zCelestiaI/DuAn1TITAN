package poly.cafe.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import poly.cafe.entity.DotGiamGia;
import poly.cafe.util.DBConnect;

public class DotGiamGiaRepository {

    public ArrayList<DotGiamGia> getAll() {
        ArrayList<DotGiamGia> list = new ArrayList<>();
        String sql = "SELECT * FROM DotGiamGia";

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                DotGiamGia dgg = new DotGiamGia();
                dgg.setMaDotGiamGia(rs.getString("MaDotGiamGia"));
                dgg.setTenDotGiamGia(rs.getString("TenDotGiamGia"));
                dgg.setPhanTramGiam(rs.getDouble("PhanTramGiam"));
                dgg.setNgayBatDau(rs.getDate("NgayBatDau"));
                dgg.setNgayKetThuc(rs.getDate("NgayKetThuc"));
                dgg.setTrangThai(rs.getBoolean("TrangThai"));
                list.add(dgg);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean add(DotGiamGia dgg) {
        String sql = """
                     INSERT INTO DotGiamGia
                     (MaDotGiamGia, TenDotGiamGia, PhanTramGiam, NgayBatDau, NgayKetThuc, TrangThai)
                     VALUES (?, ?, ?, ?, ?, ?)
                     """;

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, dgg.getMaDotGiamGia());
            ps.setString(2, dgg.getTenDotGiamGia());
            ps.setDouble(3, dgg.getPhanTramGiam());
            ps.setDate(4, new java.sql.Date(dgg.getNgayBatDau().getTime()));
            ps.setDate(5, new java.sql.Date(dgg.getNgayKetThuc().getTime()));
            ps.setBoolean(6, dgg.isTrangThai());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(DotGiamGia dgg) {
        String sql = """
                     UPDATE DotGiamGia
                     SET TenDotGiamGia = ?, PhanTramGiam = ?, NgayBatDau = ?, NgayKetThuc = ?, TrangThai = ?
                     WHERE MaDotGiamGia = ?
                     """;

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, dgg.getTenDotGiamGia());
            ps.setDouble(2, dgg.getPhanTramGiam());
            ps.setDate(3, new java.sql.Date(dgg.getNgayBatDau().getTime()));
            ps.setDate(4, new java.sql.Date(dgg.getNgayKetThuc().getTime()));
            ps.setBoolean(5, dgg.isTrangThai());
            ps.setString(6, dgg.getMaDotGiamGia());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String maDotGiamGia) {
        String sql = "DELETE FROM DotGiamGia WHERE MaDotGiamGia = ?";

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, maDotGiamGia);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}