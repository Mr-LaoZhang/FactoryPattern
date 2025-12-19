package GTS.zhizhitao.Impl.Location;

import java.util.List;

import GTS.zhizhitao.DTO.LocationDTO;
import GTS.zhizhitao.Service.LocationService;
import GTS.DatabaseConnection;
import GTS.zhizhitao.Factory.Location.LocationFactory;

import java.sql.SQLException;

public class LocationServiceImpl  implements LocationService{
    private DatabaseConnection dbc;
    public LocationServiceImpl() throws SQLException {
        dbc = new DatabaseConnection();
    }
    @Override
    public List<LocationDTO> getAll() throws Exception {
        try {
            // 获取有效的数据库连接
            return LocationFactory.getLocationDAOInstance(this.dbc.getConnection()).findAll();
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
