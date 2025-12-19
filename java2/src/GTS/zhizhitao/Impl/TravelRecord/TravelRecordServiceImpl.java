package GTS.zhizhitao.Impl.TravelRecord;

import GTS.zhizhitao.DTO.TravelRecordDTO;
import GTS.zhizhitao.Service.TravelRecordService;
import GTS.DatabaseConnection;
import GTS.zhizhitao.Factory.TravelRecord.TravelRecordFactory;

import java.sql.SQLException;
import java.util.List;

public class TravelRecordServiceImpl implements TravelRecordService {
    private DatabaseConnection dbc;
    public TravelRecordServiceImpl() throws SQLException {
        dbc = new DatabaseConnection();
    }
    @Override
    public List<TravelRecordDTO> findByUserId(Integer user_id) throws Exception {
        try {
            // 获取有效的数据库连接
            return TravelRecordFactory.getTravelRecordDAOInstance(this.dbc.getConnection()).findByUserId(user_id);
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
    @Override
    public boolean add(TravelRecordDTO vo) throws Exception {
        try {
            // 获取有效的数据库连接
            return TravelRecordFactory.getTravelRecordDAOInstance(this.dbc.getConnection()).doCreate(vo);
        }  
        catch (Exception e) {
            // 这里可以根据实际情况进行更完善的异常处理
            e.printStackTrace();
            return false;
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
