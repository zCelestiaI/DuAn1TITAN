package poly.cafe.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import poly.cafe.util.DBConnect;

public class SanPhamGiamGiaComboRepository {

    public ArrayList<String> getMaDotGiamGia() {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT MaDotGiamGia FROM DotGiamGia";

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                list.add(rs.getString("MaDotGiamGia"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public ArrayList<String> getMaSPCT() {
        ArrayList<String> list = new ArrayList<>();
        String sql = "SELECT MaSPCT FROM SanPhamChiTiet";

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {
            while (rs.next()) {
                list.add(rs.getString("MaSPCT"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}