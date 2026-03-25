package poly.cafe.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import poly.cafe.util.DBConnect;

public class ComboboxRepository {

    public ArrayList<String> getMaSanPham() {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT MaSanPham FROM SanPham";

        try (
                Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                list.add(rs.getString("MaSanPham"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public ArrayList<String> getMaMau() {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT MaMau FROM MauSac";

        try (
                Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                list.add(rs.getString("MaMau"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public ArrayList<String> getMaSize() {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT MaSize FROM KichThuoc";

        try (
                Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                list.add(rs.getString("MaSize"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public ArrayList<String> getMaChatLieu() {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT MaChatLieu FROM ChatLieu";

        try (
                Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                list.add(rs.getString("MaChatLieu"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public ArrayList<String> getMaKieuDang() {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT MaKieuDang FROM KieuDang";

        try (
                Connection con = DBConnect.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                list.add(rs.getString("MaKieuDang"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
