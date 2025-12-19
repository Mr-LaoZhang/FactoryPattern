package GTS.zhizhitao.Factory.TravelRecord;

import GTS.zhizhitao.DAO.TravelRecordDAO;
import GTS.zhizhitao.Impl.TravelRecord.TravelRecordImpl;
import java.sql.Connection;

public class TravelRecordFactory {
    public static TravelRecordDAO getTravelRecordDAOInstance(Connection conn) {
        return new TravelRecordImpl(conn);
    }
}