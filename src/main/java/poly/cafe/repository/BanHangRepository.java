package poly.cafe.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import poly.cafe.util.DBConnect;

public class BanHangRepository {

    public ArrayList<Object[]> getSanPhamBan() {
        ArrayList<Object[]> list = new ArrayList<>();

        String sql = """
            SELECT 
                spct.id,
                spct.ma_san_pham_chi_tiet,
                sp.ma_san_pham,
                ms.ten_mau_sac,
                kt.ten_kich_thuoc,
                spct.don_gia,
                spct.so_luong
            FROM San_pham_chi_tiet spct
            JOIN San_pham sp ON spct.id_san_pham = sp.id
            JOIN Mau_sac ms ON spct.id_mau_sac = ms.id
            JOIN Kich_thuoc kt ON spct.id_kich_thuoc = kt.id
        """;

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("id"), // QUAN TRỌNG
                    rs.getString("ma_san_pham_chi_tiet"),
                    rs.getString("ma_san_pham"),
                    rs.getString("ten_mau_sac"),
                    rs.getString("ten_kich_thuoc"),
                    rs.getDouble("don_gia"),
                    rs.getInt("so_luong")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public int getIdSPCT(String maSPCT) {
        String sql = "SELECT id FROM San_pham_chi_tiet WHERE ma_san_pham_chi_tiet = ?";
        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, maSPCT);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("id");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public int getSoLuongByMaSPCT(String maSPCT) {
        String sql = "SELECT so_luong FROM San_pham_chi_tiet WHERE ma_san_pham_chi_tiet = ?";
        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, maSPCT);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("so_luong");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean updateSoLuongSPCT(String maSPCT, int soLuongMoi) {
        String sql = "UPDATE San_pham_chi_tiet SET so_luong = ? WHERE ma_san_pham_chi_tiet = ?";
        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setInt(1, soLuongMoi);
            ps.setString(2, maSPCT);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}