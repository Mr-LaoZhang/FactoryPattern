package GTS.zhizhitao.Impl.Location;

import GTS.zhizhitao.DAO.LocationDAO;
import GTS.zhizhitao.DTO.LocationDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;

public class LocationImpl implements LocationDAO {
    private Connection conn;
    private PreparedStatement pstmt;

    public LocationImpl(Connection conn)  {
        this.conn = conn;
    }

    @Override
    public List<LocationDTO> findAll() throws Exception {
        String sql = "SELECT * FROM location";
        this.pstmt = this.conn.prepareStatement(sql);
        ResultSet rs = this.pstmt.executeQuery();
        List<LocationDTO> locationList = new ArrayList<>();
        while (rs.next()) {
            int location_id = rs.getInt("location_id");
            String location_name = rs.getString("location_name");
            String location_next = rs.getString("location_next");
            double location_next_distance = rs.getDouble("location_next_distance");
            LocationDTO locationDTO = new LocationDTO(location_id, location_name, location_next, location_next_distance);
            locationList.add(locationDTO);
        }
        return locationList;
    }
    
}
