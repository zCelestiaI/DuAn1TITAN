package poly.cafe.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import poly.cafe.entity.HoaDonChiTiet;
import poly.cafe.util.DBConnect;

public class HoaDonChiTietRepository {

    public boolean add(HoaDonChiTiet hdct) {
        String sql = """
            INSERT INTO Hoa_don_chi_tiet
            (id_hoa_don, id_san_pham_chi_tiet, so_luong, don_gia)
            VALUES (?, ?, ?, ?)
        """;

        try (
            Connection con = DBConnect.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setInt(1, hdct.getIdHoaDon());
            ps.setInt(2, hdct.getIdSPCT());
            ps.setInt(3, hdct.getSoLuong());
            ps.setDouble(4, hdct.getDonGia());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
}