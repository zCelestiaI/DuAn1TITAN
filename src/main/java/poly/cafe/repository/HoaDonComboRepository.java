package poly.cafe.repository;

import java.sql.*;
import java.util.ArrayList;
import poly.cafe.util.DBConnect;

public class HoaDonComboRepository {

    public ArrayList<String> getMaNhanVien() {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT ma_nhan_vien FROM Nhan_vien";

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                list.add(rs.getString("ma_nhan_vien"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public ArrayList<String> getMaKhachHang() {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT ma_khach_hang FROM Khach_hang";

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                list.add(rs.getString("ma_khach_hang"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public ArrayList<String> getMaHTTT() {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT ma_hinh_thuc_thanh_toan FROM Hinh_thuc_thanh_toan";

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                list.add(rs.getString("ma_hinh_thuc_thanh_toan"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}