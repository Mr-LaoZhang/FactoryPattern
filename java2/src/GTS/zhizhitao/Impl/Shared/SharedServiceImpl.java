package GTS.zhizhitao.Impl.Shared;

import GTS.zhizhitao.DTO.SharedDTO;
import GTS.zhizhitao.Factory.Shared.SharedFactory;
import GTS.zhizhitao.Service.SharedService;
import GTS.DatabaseConnection;
import java.sql.SQLException;
import java.util.List;

public class SharedServiceImpl implements SharedService {
    private DatabaseConnection dbc;
    public SharedServiceImpl() throws SQLException {
        dbc = new DatabaseConnection();
    }
     
    @Override
    public List<SharedDTO> getAll() {
        try {
            // 获取有效的数据库连接
            return SharedFactory.getSharedDAOInstance(this.dbc.getConnection()).findAll();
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
