package GTS.zhizhitao.Impl.Information;

import java.util.List;

import GTS.zhizhitao.DAO.InformationDAO;
import GTS.zhizhitao.DTO.InformationDTO;
import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class InformationImpl implements InformationDAO {
    private Connection conn;
    private PreparedStatement pstmt;

    public InformationImpl(Connection conn)  {
        this.conn = conn;
    }


    @Override
    public List<InformationDTO> findAll() throws Exception {
        String sql = "SELECT * FROM information";
        this.pstmt = this.conn.prepareStatement(sql);
        ResultSet rs = this.pstmt.executeQuery();
        List<InformationDTO> informationList = new ArrayList<>();
        while (rs.next()) {
            InformationDTO information = new InformationDTO();
            information.setInfo_id(rs.getInt("info_id"));
            information.setInfo_type(rs.getString("info_type"));
            information.setInfo_text(rs.getString("info_text"));
            informationList.add(information);
        }
        return informationList;
    }
    
}
