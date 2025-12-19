package GTS.zhizhitao.Factory.Bus;

import GTS.zhizhitao.DAO.BusDAO;
import GTS.zhizhitao.Impl.Bus.BusImpl;
import java.sql.Connection;

public class BusFactory {
    public static BusDAO getBusDAOInstance(Connection conn) {
        return new BusImpl(conn); 
    }
}
