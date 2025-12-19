package GTS.zhizhitao.Factory.Subway;

import GTS.zhizhitao.DAO.SubwayDAO;
import GTS.zhizhitao.Impl.Subway.SubwayImpl;
import java.sql.Connection;

public class SubwayFactory {
    public static SubwayDAO getSubwayDAOInstance(Connection conn) {
        return new SubwayImpl(conn); 
    }
}
