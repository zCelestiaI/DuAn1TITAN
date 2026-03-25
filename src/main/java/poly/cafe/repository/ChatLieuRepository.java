package poly.cafe.repository;

import java.util.List;
import poly.cafe.entity.ChatLieu;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

public class ChatLieuRepository {

    private final String GET_ALL = """
        SELECT 
            [id] AS Id,
            [ma_chat_lieu] AS Ma_chat_lieu,
            [ten_chat_lieu] AS Ten_chat_lieu,
            [trang_thai] AS Trang_thai
        FROM [dbo].[Chat_lieu]
        """;

    private final String GET_ONE = """
        SELECT 
            [id] AS Id,
            [ma_chat_lieu] AS Ma_chat_lieu,
            [ten_chat_lieu] AS Ten_chat_lieu,
            [trang_thai] AS Trang_thai
        FROM [dbo].[Chat_lieu]
        WHERE [id] = ?
        """;

    private final String INSERT = """
        INSERT INTO [dbo].[Chat_lieu]
            ([ma_chat_lieu], [ten_chat_lieu], [trang_thai])
        VALUES
            (?, ?, ?)
        """;

    private final String UPDATE = """
        UPDATE [dbo].[Chat_lieu]
        SET [ma_chat_lieu] = ?,
            [ten_chat_lieu] = ?,
            [trang_thai] = ?
        WHERE [id] = ?
        """;

    private final String DELETE = """
        DELETE FROM [dbo].[Chat_lieu]
        WHERE [id] = ?
        """;
    
    private final String CHECK_DUPLICATE_TEN = """
        SELECT [id] AS Id, [ma_chat_lieu] AS Ma_chat_lieu, [ten_chat_lieu] AS Ten_chat_lieu, [trang_thai] AS Trang_thai
        FROM [dbo].[Chat_lieu] WHERE [ten_chat_lieu] = ?
        """;

    public ChatLieu checkTrungTen(String tenChatLieu) {
        return XQuery.getSingleBean(ChatLieu.class, CHECK_DUPLICATE_TEN, tenChatLieu);
    }

    public List<ChatLieu> getAll() {
        return XQuery.getBeanList(ChatLieu.class, GET_ALL);
    }

    public ChatLieu getOne(int id) {
        return XQuery.getSingleBean(ChatLieu.class, GET_ONE, id);
    }

    public void add(ChatLieu c) {
        XJdbc.executeUpdate(INSERT,
                c.getMa_chat_lieu(),
                c.getTen_chat_lieu(),
                c.isTrang_thai());
    }

    public void update(ChatLieu c) {
        XJdbc.executeUpdate(UPDATE,
                c.getMa_chat_lieu(),
                c.getTen_chat_lieu(),
                c.isTrang_thai(),
                c.getId());
    }

    public void delete(int id) {
        XJdbc.executeUpdate(DELETE, id);
    }
}