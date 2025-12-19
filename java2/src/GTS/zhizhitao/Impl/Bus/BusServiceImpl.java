package GTS.zhizhitao.Impl.Bus;

import GTS.zhizhitao.DTO.BusDTO;
import GTS.zhizhitao.Factory.Bus.BusFactory;

import GTS.zhizhitao.Service.BusService;
import GTS.DatabaseConnection;

import java.sql.SQLException;
import java.util.List;

public class BusServiceImpl implements BusService {
    private DatabaseConnection dbc;

    public BusServiceImpl() throws SQLException {
        dbc = new DatabaseConnection();
    }

    @Override
    public List<BusDTO> getAll() {
        try {
            // 获取有效的数据库连接
            return BusFactory.getBusDAOInstance(this.dbc.getConnection()).findAll();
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
