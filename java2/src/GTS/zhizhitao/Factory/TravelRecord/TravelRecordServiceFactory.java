package GTS.zhizhitao.Factory.TravelRecord;

import GTS.zhizhitao.Service.TravelRecordService;
import GTS.zhizhitao.Impl.TravelRecord.TravelRecordServiceImpl;


public class TravelRecordServiceFactory {
    public static TravelRecordService getTravelRecordServiceInstance() throws Exception {
        return new TravelRecordServiceImpl();
    }
}
