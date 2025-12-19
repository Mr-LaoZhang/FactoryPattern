package GTS.zhizhitao.Factory.Location;

import GTS.zhizhitao.Impl.Location.LocationServiceImpl;
import GTS.zhizhitao.Service.LocationService;

public class LocationServiceFactory {
    public static LocationService getLocationServiceInstance() throws Exception {
        return new LocationServiceImpl(); 
    }
}
