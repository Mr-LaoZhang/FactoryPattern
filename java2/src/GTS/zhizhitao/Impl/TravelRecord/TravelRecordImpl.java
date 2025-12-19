package GTS.zhizhitao.Impl.TravelRecord;


import GTS.zhizhitao.DAO.TravelRecordDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.ArrayList;
import GTS.zhizhitao.DTO.TravelRecordDTO;
import java.sql.ResultSet;




public class TravelRecordImpl implements TravelRecordDAO{
    private Connection conn;
    private PreparedStatement pstmt;

    public TravelRecordImpl(Connection conn)  {
        this.conn = conn;
    }

    /**
     * 根据用户id查询该用户的所有旅行记录
     * @param user_id 
     * @return List<TravelRecordDTO>
     * @throws Exception
     */
    
    @Override
    public List<TravelRecordDTO> findByUserId(Integer user_id) throws Exception {
        String sql = "SELECT * FROM travelrecord WHERE user_id = ?";
        this.pstmt = this.conn.prepareStatement(sql);
        this.pstmt.setInt(1, user_id);
        ResultSet rs = this.pstmt.executeQuery();
        List<TravelRecordDTO> travelRecordList = new ArrayList<>();
        while (rs.next()) {
            TravelRecordDTO travelRecord = new TravelRecordDTO();
            travelRecord.setUser_id(rs.getInt("user_id"));
            travelRecord.setTravel_time(rs.getString("travel_time"));
            travelRecord.setTravel_type(rs.getString("travel_type"));
            travelRecord.setTravel_start(rs.getString("travel_start"));
            travelRecord.setTravel_end(rs.getString("travel_end"));
            travelRecord.setTravel_distance(rs.getDouble("travel_distance"));
            travelRecord.setTravel_emission(rs.getDouble("travel_emission"));
            travelRecordList.add(travelRecord);
        }
        return travelRecordList;
    }

    @Override
    public boolean doCreate(TravelRecordDTO vo) throws Exception {
        String sql = "INSERT INTO travelrecord (user_id, travel_time, travel_type, travel_start, travel_end, travel_distance, travel_emission) VALUES (?, ?, ?, ?, ?, ?, ?)";
        this.pstmt = this.conn.prepareStatement(sql);
        this.pstmt.setInt(1, vo.getUser_id());
        this.pstmt.setString(2, vo.getTravel_time());
        this.pstmt.setString(3, vo.getTravel_type());
        this.pstmt.setString(4, vo.getTravel_start());
        this.pstmt.setString(5, vo.getTravel_end());
        this.pstmt.setDouble(6, vo.getTravel_distance());
        this.pstmt.setDouble(7, vo.getTravel_emission());
        return this.pstmt.executeUpdate() > 0;
    }
    
}