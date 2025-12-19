package GTS.zhizhitao.Impl.Subway;

import GTS.DatabaseConnection;
import java.sql.SQLException;
import java.util.List;
import GTS.zhizhitao.DTO.SubwayDTO;
import GTS.zhizhitao.Service.SubwayService;
import GTS.zhizhitao.Factory.Subway.SubwayFactory;

public class SubwayServiceImpl implements SubwayService {
    private DatabaseConnection dbc;
    public SubwayServiceImpl() throws SQLException {
        dbc = new DatabaseConnection();
    }
     
    @Override
    public List<SubwayDTO> getAll() {
        try {
            // 获取有效的数据库连接
            return SubwayFactory.getSubwayDAOInstance(this.dbc.getConnection()).findAll();
        }
        catch (Exception e) {
            // 这里可以根据实际情况进行更完善的异常处理
            e.printStackTrace();
            return null;
        }
        finally {
            try {
                this.dbc.closeAll(null, null);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
}
