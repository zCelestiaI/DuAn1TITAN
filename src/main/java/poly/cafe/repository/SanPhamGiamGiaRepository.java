package poly.cafe.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import poly.cafe.entity.SanPhamGiamGia;
import poly.cafe.util.DBConnect;

public class SanPhamGiamGiaRepository {

    public ArrayList<SanPhamGiamGia> getAll() {
        ArrayList<SanPhamGiamGia> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPhamGiamGia";

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                SanPhamGiamGia spgg = new SanPhamGiamGia();
                spgg.setMaSPGG(rs.getString("MaSPGG"));
                spgg.setMaDotGiamGia(rs.getString("MaDotGiamGia"));
                spgg.setMaSPCT(rs.getString("MaSPCT"));
                spgg.setGiaTruocGiam(rs.getDouble("GiaTruocGiam"));
                spgg.setGiaSauGiam(rs.getDouble("GiaSauGiam"));
                list.add(spgg);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean add(SanPhamGiamGia spgg) {
        String sql = """
                     INSERT INTO SanPhamGiamGia
                     (MaSPGG, MaDotGiamGia, MaSPCT, GiaTruocGiam, GiaSauGiam)
                     VALUES (?, ?, ?, ?, ?)
                     """;

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, spgg.getMaSPGG());
            ps.setString(2, spgg.getMaDotGiamGia());
            ps.setString(3, spgg.getMaSPCT());
            ps.setDouble(4, spgg.getGiaTruocGiam());
            ps.setDouble(5, spgg.getGiaSauGiam());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(SanPhamGiamGia spgg) {
        String sql = """
                     UPDATE SanPhamGiamGia
                     SET MaDotGiamGia = ?, MaSPCT = ?, GiaTruocGiam = ?, GiaSauGiam = ?
                     WHERE MaSPGG = ?
                     """;

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, spgg.getMaDotGiamGia());
            ps.setString(2, spgg.getMaSPCT());
            ps.setDouble(3, spgg.getGiaTruocGiam());
            ps.setDouble(4, spgg.getGiaSauGiam());
            ps.setString(5, spgg.getMaSPGG());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(String maSPGG) {
        String sql = "DELETE FROM SanPhamGiamGia WHERE MaSPGG = ?";

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, maSPGG);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}