package GTS.zhizhitao.Factory.Location;

import GTS.zhizhitao.DAO.LocationDAO;
import GTS.zhizhitao.Impl.Location.LocationImpl;

import java.sql.Connection;

public class LocationFactory {
    public static LocationDAO getLocationDAOInstance(Connection conn) {
        return new LocationImpl(conn); 
    }
}
