package poly.cafe.repository;

import java.util.List;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

public class KichThuocRepository {

    private final String GET_ALL = """
        SELECT
            [id] AS Id,
            [ma_kich_thuoc] AS Ma_kich_thuoc,
            [ten_kich_thuoc] AS Ten_kich_thuoc,
            [trang_thai] AS Trang_thai
        FROM [dbo].[Kich_thuoc]
        ORDER BY [id] DESC
        """;

    private final String GET_ONE = """
        SELECT
            [id] AS Id,
            [ma_kich_thuoc] AS Ma_kich_thuoc,
            [ten_kich_thuoc] AS Ten_kich_thuoc,
            [trang_thai] AS Trang_thai
        FROM [dbo].[Kich_thuoc]
        WHERE [id] = ?
        """;

    private final String INSERT = """
        INSERT INTO [dbo].[Kich_thuoc]
            ([ma_kich_thuoc], [ten_kich_thuoc], [trang_thai])
        VALUES
            (?, ?, ?)
        """;

    private final String UPDATE = """
        UPDATE [dbo].[Kich_thuoc]
        SET [ma_kich_thuoc] = ?,
            [ten_kich_thuoc] = ?,
            [trang_thai] = ?
        WHERE [id] = ?
        """;

    private final String DELETE = """
        DELETE FROM [dbo].[Kich_thuoc]
        WHERE [id] = ?
        """;
    
    private final String CHECK_DUPLICATE_TEN = """
        SELECT [id] AS Id, [ma_kich_thuoc] AS Ma_kich_thuoc, [ten_kich_thuoc] AS Ten_kich_thuoc, [trang_thai] AS Trang_thai
        FROM [dbo].[Kich_thuoc] WHERE [ten_kich_thuoc] = ?
        """;

    public KichThuoc checkTrungTen(String tenKichThuoc) {
        return XQuery.getSingleBean(KichThuoc.class, CHECK_DUPLICATE_TEN, tenKichThuoc);
    }

    public List<KichThuoc> getAll() {
        return XQuery.getBeanList(KichThuoc.class, GET_ALL);
    }

    public KichThuoc getOne(int id) {
        return XQuery.getSingleBean(KichThuoc.class, GET_ONE, id);
    }

    public void add(KichThuoc kt) {
        XJdbc.executeUpdate(
                INSERT,
                kt.getMa_kich_thuoc(),
                kt.getTen_kich_thuoc(),
                kt.isTrang_thai()
        );
    }

    public void update(KichThuoc kt) {
        XJdbc.executeUpdate(
                UPDATE,
                kt.getMa_kich_thuoc(),
                kt.getTen_kich_thuoc(),
                kt.isTrang_thai(),
                kt.getId()
        );
    }

    public void delete(int id) {
        XJdbc.executeUpdate(DELETE, id);
    }
}