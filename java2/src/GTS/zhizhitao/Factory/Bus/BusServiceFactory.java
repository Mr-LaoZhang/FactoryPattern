package GTS.zhizhitao.Factory.Bus;

import GTS.zhizhitao.Service.BusService;
import GTS.zhizhitao.Impl.Bus.BusServiceImpl;

public class BusServiceFactory {
    public static BusService getBusServiceInstance() throws Exception {
        return new BusServiceImpl(); 
    }
    
}
