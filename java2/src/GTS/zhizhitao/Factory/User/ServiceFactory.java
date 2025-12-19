package GTS.zhizhitao.Factory.User;

import GTS.zhizhitao.Service.UserService;
import GTS.zhizhitao.Impl.User.ServiceImpl;

public class ServiceFactory {
    // 定义一个静态方法，用于获取UserService接口的实例，返回UserService接口的实现类对象，这里返回的是ServiceImpl对象
    public static UserService getUserServiceInstance() throws Exception {
        return new ServiceImpl();// 调用ServiceImpl的无参构造函数
    }
}
