package GTS.zhizhitao.Factory.Shared;

import GTS.zhizhitao.Service.SharedService;
import GTS.zhizhitao.Impl.Shared.SharedServiceImpl;
public class SharedServiceFactory {
    public static SharedService getSharedServiceInstance() throws Exception{
        return new SharedServiceImpl();
    }
}
