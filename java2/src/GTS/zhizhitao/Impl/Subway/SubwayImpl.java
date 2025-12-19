package GTS.zhizhitao.Impl.Subway;
import GTS.zhizhitao.DAO.SubwayDAO;
import GTS.zhizhitao.DTO.SubwayDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;


public class SubwayImpl implements SubwayDAO{
    private Connection conn;
    private PreparedStatement pstmt;

    public SubwayImpl(Connection conn)  {
        this.conn = conn;
    }

    @Override
    public List<SubwayDTO> findAll() throws Exception {
        String sql = "SELECT * FROM subway";
        this.pstmt = this.conn.prepareStatement(sql);
        ResultSet rs = this.pstmt.executeQuery();
        List<SubwayDTO> subwayList = new ArrayList<>();
        while (rs.next()) {
            SubwayDTO subway = new SubwayDTO();
            subway.setSubway_id(rs.getInt("subway_id"));
            subway.setSubway_name(rs.getString("subway_name"));
            subway.setSubway_time(rs.getString("subway_time"));
            subway.setSubway_driving(rs.getString("subway_driving"));
            subwayList.add(subway);
        }
        return subwayList;
    }
    
}
