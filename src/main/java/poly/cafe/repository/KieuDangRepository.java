package poly.cafe.repository;

import java.util.List;
import poly.cafe.entity.KieuDang;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

public class KieuDangRepository {

    private final String GET_ALL = """
        SELECT 
            [id] AS Id,
            [ma_kieu_dang] AS Ma_kieu_dang,
            [ten_kieu_dang] AS Ten_kieu_dang,
            [trang_thai] AS Trang_thai
        FROM [dbo].[Kieu_dang]
        """;

    private final String GET_ONE = """
        SELECT 
            [id] AS Id,
            [ma_kieu_dang] AS Ma_kieu_dang,
            [ten_kieu_dang] AS Ten_kieu_dang,
            [trang_thai] AS Trang_thai
        FROM [dbo].[Kieu_dang]
        WHERE [id] = ?
        """;

    private final String INSERT = """
        INSERT INTO [dbo].[Kieu_dang]
            ([ma_kieu_dang], [ten_kieu_dang], [trang_thai])
        VALUES
            (?, ?, ?)
        """;

    private final String UPDATE = """
        UPDATE [dbo].[Kieu_dang]
        SET [ma_kieu_dang] = ?,
            [ten_kieu_dang] = ?,
            [trang_thai] = ?
        WHERE [id] = ?
        """;

    private final String DELETE = """
        DELETE FROM [dbo].[Kieu_dang]
        WHERE [id] = ?
        """;
    
    private final String CHECK_DUPLICATE_TEN = """
        SELECT [id] AS Id, [ma_kieu_dang] AS Ma_kieu_dang, [ten_kieu_dang] AS Ten_kieu_dang, [trang_thai] AS Trang_thai
        FROM [dbo].[Kieu_dang] WHERE [ten_kieu_dang] = ?
        """;

    public KieuDang checkTrungTen(String tenKieuDang) {
        return XQuery.getSingleBean(KieuDang.class, CHECK_DUPLICATE_TEN, tenKieuDang);
    }

    public List<KieuDang> getAll() {
        return XQuery.getBeanList(KieuDang.class, GET_ALL);
    }

    public KieuDang getOne(int id) {
        return XQuery.getSingleBean(KieuDang.class, GET_ONE, id);
    }

    public void add(KieuDang k) {
        XJdbc.executeUpdate(INSERT,
                k.getMa_kieu_dang(),
                k.getTen_kieu_dang(),
                k.isTrang_thai());
    }

    public void update(KieuDang k) {
        XJdbc.executeUpdate(UPDATE,
                k.getMa_kieu_dang(),
                k.getTen_kieu_dang(),
                k.isTrang_thai(),
                k.getId());
    }

    public void delete(int id) {
        XJdbc.executeUpdate(DELETE, id);
    }
}