package poly.cafe.repository;

import java.util.List;
import poly.cafe.entity.MauSac;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

public class MauSacRepository {

    private final String GET_ALL = """
        SELECT
            [id] AS Id,
            [ma_mau_sac] AS Ma_mau_sac,
            [ten_mau_sac] AS Ten_mau_sac,
            [trang_thai] AS Trang_thai
        FROM [dbo].[Mau_sac]
        ORDER BY [id] DESC
        """;

    private final String GET_ONE = """
        SELECT
            [id] AS Id,
            [ma_mau_sac] AS Ma_mau_sac,
            [ten_mau_sac] AS Ten_mau_sac,
            [trang_thai] AS Trang_thai
        FROM [dbo].[Mau_sac]
        WHERE [id] = ?
        """;

    private final String INSERT = """
        INSERT INTO [dbo].[Mau_sac]
            ([ma_mau_sac], [ten_mau_sac], [trang_thai])
        VALUES
            (?, ?, ?)
        """;

    private final String UPDATE = """
        UPDATE [dbo].[Mau_sac]
        SET [ma_mau_sac] = ?,
            [ten_mau_sac] = ?,
            [trang_thai] = ?
        WHERE [id] = ?
        """;

    private final String DELETE = """
        DELETE FROM [dbo].[Mau_sac]
        WHERE [id] = ?
        """;
    
    private final String CHECK_DUPLICATE_TEN = """
        SELECT [id] AS Id, [ma_mau_sac] AS Ma_mau_sac, [ten_mau_sac] AS Ten_mau_sac, [trang_thai] AS Trang_thai
        FROM [dbo].[Mau_sac] WHERE [ten_mau_sac] = ?
        """;

    public MauSac checkTrungTen(String tenMauSac) {
        return XQuery.getSingleBean(MauSac.class, CHECK_DUPLICATE_TEN, tenMauSac);
    }

    public List<MauSac> getAll() {
        return XQuery.getBeanList(MauSac.class, GET_ALL);
    }

    public MauSac getOne(int id) {
        return XQuery.getSingleBean(MauSac.class, GET_ONE, id);
    }

    public void add(MauSac ms) {
        XJdbc.executeUpdate(
                INSERT,
                ms.getMa_mau_sac(),
                ms.getTen_mau_sac(),
                ms.isTrang_thai()
        );
    }

    public void update(MauSac ms) {
        XJdbc.executeUpdate(
                UPDATE,
                ms.getMa_mau_sac(),
                ms.getTen_mau_sac(),
                ms.isTrang_thai(),
                ms.getId()
        );
    }

    public void delete(int id) {
        XJdbc.executeUpdate(DELETE, id);
    }
}