package GTS.zhizhitao.Impl.Bus;

import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import GTS.zhizhitao.DAO.BusDAO;
import GTS.zhizhitao.DTO.BusDTO;

public class BusImpl implements BusDAO {
    private Connection conn;
    private PreparedStatement pstmt;

    public BusImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List<BusDTO> findAll() throws Exception {
        String sql = "SELECT * FROM bus";
        this.pstmt = this.conn.prepareStatement(sql);
        ResultSet rs = this.pstmt.executeQuery();
        List<BusDTO> busList = new ArrayList<>();
        while (rs.next()) {
            BusDTO bus = new BusDTO();
            bus.setBus_id(rs.getInt("bus_id"));
            bus.setBus_stop_name(rs.getString("bus_stop_name"));
            bus.setBus_time(rs.getString("bus_time"));
            bus.setBus_driving(rs.getString("bus_driving"));
            busList.add(bus);
        }
        return busList;

    }
}