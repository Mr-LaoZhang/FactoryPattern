package GTS.zhizhitao.Factory.Subway;
import GTS.zhizhitao.Service.SubwayService;
import GTS.zhizhitao.Impl.Subway.SubwayServiceImpl;

public class SubwayServiceFactory {
    public static SubwayService getSubwayServiceInstance() throws Exception {
        return new SubwayServiceImpl(); 
    }
}
