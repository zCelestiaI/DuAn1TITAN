package poly.cafe.repository;

import java.util.List;
import poly.cafe.SanPham;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

public class SanPhamRepository {

    private final String GET_ALL = """
        SELECT 
            [id] AS Id,
            [id_chat_lieu] AS Id_chat_lieu,
            [id_kieu_dang] AS Id_kieu_dang,
            [ma_san_pham] AS Ma_san_pham,
            [ten_san_pham] AS Ten_san_pham,
            [trang_thai] AS Trang_thai
        FROM [dbo].[San_pham]
        ORDER BY [id] DESC
        """;

    private final String GET_ONE = """
        SELECT 
            [id] AS Id,
            [id_chat_lieu] AS Id_chat_lieu,
            [id_kieu_dang] AS Id_kieu_dang,
            [ma_san_pham] AS Ma_san_pham,
            [ten_san_pham] AS Ten_san_pham,
            [trang_thai] AS Trang_thai
        FROM [dbo].[San_pham]
        WHERE [id] = ?
        """;

    private final String INSERT = """
        INSERT INTO [dbo].[San_pham]
            ([id_chat_lieu], [id_kieu_dang], [ma_san_pham], [ten_san_pham], [trang_thai])
        VALUES
            (?, ?, ?, ?, ?)
        """;

    private final String UPDATE = """
        UPDATE [dbo].[San_pham]
        SET [id_chat_lieu] = ?,
            [id_kieu_dang] = ?,
            [ma_san_pham] = ?,
            [ten_san_pham] = ?,
            [trang_thai] = ?
        WHERE [id] = ?
        """;

    private final String DELETE = """
        DELETE FROM [dbo].[San_pham]
        WHERE [id] = ?
        """;

    public List<SanPham> getAll() {
        return XQuery.getBeanList(SanPham.class, GET_ALL);
    }

    public SanPham getOne(int id) {
        return XQuery.getSingleBean(SanPham.class, GET_ONE, id);
    }

    public void add(SanPham s) {
        XJdbc.executeUpdate(
                INSERT,
                s.getId_chat_lieu(),
                s.getId_kieu_dang(),
                s.getMa_san_pham(),
                s.getTen_san_pham(),
                s.isTrang_thai()
        );
    }

    public void update(SanPham s) {
        XJdbc.executeUpdate(
                UPDATE,
                s.getId_chat_lieu(),
                s.getId_kieu_dang(),
                s.getMa_san_pham(),
                s.getTen_san_pham(),
                s.isTrang_thai(),
                s.getId()
        );
    }

    public void delete(int id) {
        XJdbc.executeUpdate(DELETE, id);
    }
}