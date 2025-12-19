package GTS.zhizhitao.Impl.Shared;
import GTS.zhizhitao.DAO.SharedDAO;
import GTS.zhizhitao.DTO.SharedDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;

public class SharedImpl implements SharedDAO{
    private Connection conn;
    private PreparedStatement pstmt;

    public SharedImpl(Connection conn)  {
        this.conn = conn;
    }

    @Override
    public List<SharedDTO> findAll() throws Exception {
        //根据shared_tool_type不同将查询结果分为bike和vehicle两种类型
        String sql = "SELECT * FROM shared WHERE shared_tool_type = ?";
        this.pstmt = this.conn.prepareStatement(sql);
        this.pstmt.setString(1, "bike");
        ResultSet rs = this.pstmt.executeQuery();
        List<SharedDTO> sharedList = new ArrayList<>();
        while (rs.next()) {
            SharedDTO shared = new SharedDTO();
            shared.setShared_id(rs.getInt("shared_id"));
            shared.setShared_tool_type(rs.getString("shared_tool_type"));
            shared.setShared_place(rs.getString("shared_place"));
            shared.setShared_state(rs.getString("shared_state"));
            shared.setShared_available_count(rs.getInt("shared_available_count"));
            sharedList.add(shared);
        }
        this.pstmt = this.conn.prepareStatement(sql);
        this.pstmt.setString(1, "vehicle");
        rs = this.pstmt.executeQuery();
        while (rs.next()) {
            SharedDTO shared = new SharedDTO();
            shared.setShared_id(rs.getInt("shared_id"));
            shared.setShared_tool_type(rs.getString("shared_tool_type"));
            shared.setShared_place(rs.getString("shared_place"));
            shared.setShared_state(rs.getString("shared_state"));
            shared.setShared_available_count(rs.getInt("shared_available_count"));
            sharedList.add(shared);
        }
        return sharedList;
    }

}
