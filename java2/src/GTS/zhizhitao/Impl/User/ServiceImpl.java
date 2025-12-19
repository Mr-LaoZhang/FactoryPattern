package GTS.zhizhitao.Impl.User;

import GTS.zhizhitao.DTO.UserDTO;
import GTS.zhizhitao.Factory.User.UserFactory;
import GTS.zhizhitao.Service.UserService;
import GTS.DatabaseConnection;
import java.sql.SQLException;
import java.util.List;

public class ServiceImpl implements UserService {
    private DatabaseConnection dbc;
    /**
     * 构造函数，用于初始化数据库连接对象
     * 创建ServiceImpl对象时，会自动调用该构造函数，用于初始化数据库连接对象
     * 这样就可以在ServiceImpl类中使用数据库连接对象进行数据库操作了
     * @throws SQLException
     */
    public ServiceImpl() throws SQLException {
        dbc = new DatabaseConnection();
    }

    /**
     * 实现数据的增加操作,增加一个用户信息
     * 
     * @param user 要增加的用户信息
     * @return 增加成功返回用户编号，否则返回-1
     * @throws Exception SQL执行异常
     */
    @Override
    public int add(UserDTO user) throws Exception {
        try {
            // this.dbc.getConnection()是获取数据库连接对象，UserFactory.getUserDAOInstance(this.dbc.getConnection())是获取UserDAO接口的实例
            // .findByUser_id(user.getUser_id())是调用UserDAO接口的findByUser_id()方法，判断用户编号是否已经存在
            // 通过工厂类获取 UserDAO 实例，然后调用 findByUser_id 方法查询指定用户 ID 的用户信息，最后根据返回值是否为 null.
            return UserFactory.getUserDAOInstance(this.dbc.getConnection()).doCreate(user);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            this.dbc.closeAll(null, null);
        }
        return -1;
    }

    @Override
    public boolean Update(UserDTO user) throws Exception {
        try {
            return UserFactory.getUserDAOInstance(this.dbc.getConnection()).doUpdate(user);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            this.dbc.closeAll(null, null);
        }
        return false;
    }

    @Override
    public boolean delete(UserDTO user) throws Exception {
        try {
            return UserFactory.getUserDAOInstance(this.dbc.getConnection()).doRemove(user);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            this.dbc.closeAll(null, null);
        }
        return false;
    }

    @Override
    public UserDTO getByID(int user) throws Exception {
        try {
            return UserFactory.getUserDAOInstance(this.dbc.getConnection()).findByUser_id(user);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            this.dbc.closeAll(null, null);
        }
        return null;
    }

    @Override
    public UserDTO getByName(String user) throws Exception {
        try {
            return UserFactory.getUserDAOInstance(this.dbc.getConnection()).findByUser_name(user);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            this.dbc.closeAll(null, null);
        }
        return null;
    }
    @Override
    public List<UserDTO> findByuser_CCE() throws Exception {
        try {
            return UserFactory.getUserDAOInstance(this.dbc.getConnection()).findByuser_CCE();
        }
        catch(Exception e) {
            e.printStackTrace();
        }
        finally {
            this.dbc.closeAll(null, null);
        }
        return null;
    }

}
