package poly.cafe.repository;

import java.util.List;
import poly.cafe.SanPhamChiTiet;
import poly.cafe.entity.SanPhamChiTiet;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

public class SanPhamChiTietRepository {

    // JOIN với bảng San_pham để lấy ra id_chat_lieu và id_kieu_dang cho Table
    private final String GET_ALL = """
        SELECT
            spct.[id] AS Id,
            spct.[id_san_pham] AS Id_san_pham,
            sp.[id_chat_lieu] AS Id_chat_lieu,
            sp.[id_kieu_dang] AS Id_kieu_dang,
            spct.[id_mau_sac] AS Id_mau_sac,
            spct.[id_kich_thuoc] AS Id_kich_thuoc,
            spct.[ma_san_pham_chi_tiet] AS Ma_spct,
            spct.[don_gia] AS Don_gia,
            spct.[so_luong] AS So_luong,
            spct.[trang_thai] AS Trang_thai
        FROM [dbo].[San_pham_chi_tiet] spct
        JOIN [dbo].[San_pham] sp ON spct.id_san_pham = sp.id
        ORDER BY spct.[id] DESC
        """;

    private final String GET_ONE = """
        SELECT
            spct.[id] AS Id,
            spct.[id_san_pham] AS Id_san_pham,
            sp.[id_chat_lieu] AS Id_chat_lieu,
            sp.[id_kieu_dang] AS Id_kieu_dang,
            spct.[id_mau_sac] AS Id_mau_sac,
            spct.[id_kich_thuoc] AS Id_kich_thuoc,
            spct.[ma_san_pham_chi_tiet] AS Ma_spct,
            spct.[don_gia] AS Don_gia,
            spct.[so_luong] AS So_luong,
            spct.[trang_thai] AS Trang_thai
        FROM [dbo].[San_pham_chi_tiet] spct
        JOIN [dbo].[San_pham] sp ON spct.id_san_pham = sp.id
        WHERE spct.[id] = ?
        """;

    // INSERT chỉ dùng các cột có thực trong bảng San_pham_chi_tiet
    private final String INSERT = """
        INSERT INTO [dbo].[San_pham_chi_tiet]
            ([id_san_pham], [id_mau_sac], [id_kich_thuoc],
             [ma_san_pham_chi_tiet], [don_gia], [so_luong], [trang_thai])
        VALUES
            (?, ?, ?, ?, ?, ?, ?)
        """;

    // UPDATE cũng chỉ dùng các cột của bảng San_pham_chi_tiet
    private final String UPDATE = """
        UPDATE [dbo].[San_pham_chi_tiet]
        SET [id_san_pham] = ?,
            [id_mau_sac] = ?,
            [id_kich_thuoc] = ?,
            [ma_san_pham_chi_tiet] = ?,
            [don_gia] = ?,
            [so_luong] = ?,
            [trang_thai] = ?
        WHERE [id] = ?
        """;

    private final String DELETE = """
        DELETE FROM [dbo].[San_pham_chi_tiet]
        WHERE [id] = ?
        """;

    
    // Câu SQL lấy SPCT theo ID Sản phẩm cha
    private final String GET_BY_ID_SP = """
        SELECT
            spct.[id] AS Id,
            spct.[id_san_pham] AS Id_san_pham,
            sp.[id_chat_lieu] AS Id_chat_lieu,
            sp.[id_kieu_dang] AS Id_kieu_dang,
            spct.[id_mau_sac] AS Id_mau_sac,
            spct.[id_kich_thuoc] AS Id_kich_thuoc,
            spct.[ma_san_pham_chi_tiet] AS Ma_spct,
            spct.[don_gia] AS Don_gia,
            spct.[so_luong] AS So_luong,
            spct.[trang_thai] AS Trang_thai
        FROM [dbo].[San_pham_chi_tiet] spct
        JOIN [dbo].[San_pham] sp ON spct.id_san_pham = sp.id
        WHERE spct.[id_san_pham] = ?
        ORDER BY spct.[id] DESC
        """;

    // Câu SQL check trùng SPCT (cùng Sản phẩm, cùng Màu, cùng Size)
    private final String CHECK_DUPLICATE = """
        SELECT
            spct.[id] AS Id,
            spct.[id_san_pham] AS Id_san_pham,
            sp.[id_chat_lieu] AS Id_chat_lieu,
            sp.[id_kieu_dang] AS Id_kieu_dang,
            spct.[id_mau_sac] AS Id_mau_sac,
            spct.[id_kich_thuoc] AS Id_kich_thuoc,
            spct.[ma_san_pham_chi_tiet] AS Ma_spct,
            spct.[don_gia] AS Don_gia,
            spct.[so_luong] AS So_luong,
            spct.[trang_thai] AS Trang_thai
        FROM [dbo].[San_pham_chi_tiet] spct
        JOIN [dbo].[San_pham] sp ON spct.id_san_pham = sp.id
        WHERE spct.[id_san_pham] = ? AND spct.[id_mau_sac] = ? AND spct.[id_kich_thuoc] = ?
        """;

    // Hàm gọi lấy danh sách SPCT theo Sản Phẩm
    public List<SanPhamChiTiet> getBySanPhamId(int idSanPham) {
        return XQuery.getBeanList(SanPhamChiTiet.class, GET_BY_ID_SP, idSanPham);
    }

    // Hàm gọi check trùng
    // Trả về đối tượng SanPhamChiTiet nếu đã tồn tại, trả về null nếu chưa tồn tại
    public SanPhamChiTiet checkDuplicate(int idSanPham, int idMauSac, int idKichThuoc) {
        return XQuery.getSingleBean(SanPhamChiTiet.class, CHECK_DUPLICATE, idSanPham, idMauSac, idKichThuoc);
    }
    public List<SanPhamChiTiet> getAll() {
        return XQuery.getBeanList(SanPhamChiTiet.class, GET_ALL);
    }

    public SanPhamChiTiet getOne(int id) {
        return XQuery.getSingleBean(SanPhamChiTiet.class, GET_ONE, id);
    }

    public void add(SanPhamChiTiet spct) {
        XJdbc.executeUpdate(
                INSERT,
                spct.getId_san_pham(),
                spct.getId_mau_sac(),
                spct.getId_kich_thuoc(),
                spct.getMa_spct(),
                spct.getDon_gia(),
                spct.getSo_luong(),
                spct.isTrang_thai()
        );
    }

    public void update(SanPhamChiTiet spct) {
        XJdbc.executeUpdate(
                UPDATE,
                spct.getId_san_pham(),
                spct.getId_mau_sac(),
                spct.getId_kich_thuoc(),
                spct.getMa_spct(),
                spct.getDon_gia(),
                spct.getSo_luong(),
                spct.isTrang_thai(),
                spct.getId()
        );
    }

    public void delete(int id) {
        XJdbc.executeUpdate(DELETE, id);
    }
}