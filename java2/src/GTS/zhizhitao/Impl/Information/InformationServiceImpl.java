package GTS.zhizhitao.Impl.Information;

import GTS.zhizhitao.Service.InformationService;
import GTS.zhizhitao.DTO.InformationDTO;
import GTS.DatabaseConnection;
import GTS.zhizhitao.Factory.Information.InformationFactory;

import java.util.List;
import java.sql.SQLException;

public class InformationServiceImpl implements InformationService {
    private DatabaseConnection dbc;

    public InformationServiceImpl() throws SQLException {
        dbc = new DatabaseConnection();
    }

    @Override
    public List<InformationDTO> getAll() throws Exception {
        try {
            // 获取有效的数据库连接
            return InformationFactory.getInformationDAOInstance(this.dbc.getConnection()).findAll();
        } catch (Exception e) {
            // 这里可以根据实际情况进行更完善的异常处理
            e.printStackTrace();
            return null;
        } finally {
            try {
                this.dbc.closeAll(null, null);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
