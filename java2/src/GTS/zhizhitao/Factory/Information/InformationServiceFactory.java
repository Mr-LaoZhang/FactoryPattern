package GTS.zhizhitao.Factory.Information;
import GTS.zhizhitao.Service.InformationService;
import GTS.zhizhitao.Impl.Information.InformationServiceImpl;

public class InformationServiceFactory {
    public static InformationService getInformationServiceInstance() throws Exception {
        return new InformationServiceImpl();
    }
}
