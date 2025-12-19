package GTS.zhizhitao.Factory.User;

import GTS.zhizhitao.DAO.UserDAO;
import GTS.zhizhitao.Impl.User.UserImpl;
import java.sql.Connection;

public class UserFactory {
    // 静态工厂方法，根据传入的数据库连接对象返回DAO实例,Connection conn 是数据库连接对象，用于与数据库进行交互。
    public static UserDAO getUserDAOInstance(Connection conn) {
        return new UserImpl(conn);// 这里可以根据需要返回不同的DAO实现类实例
    }
}
