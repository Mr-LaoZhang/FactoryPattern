package GTS.zhizhitao.Factory.Information;

import GTS.zhizhitao.DAO.InformationDAO;
import GTS.zhizhitao.Impl.Information.InformationImpl;
import java.sql.Connection;

public class InformationFactory{
    public static InformationDAO getInformationDAOInstance(Connection conn) {
        return new InformationImpl(conn); 
    }
}
