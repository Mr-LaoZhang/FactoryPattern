package GTS.zhizhitao.Factory.Shared;

import GTS.zhizhitao.DAO.SharedDAO;
import GTS.zhizhitao.Impl.Shared.SharedImpl;

import java.sql.Connection;
public class SharedFactory {
    public static SharedDAO getSharedDAOInstance(Connection conn) {
        return new SharedImpl(conn); 
    }
}
