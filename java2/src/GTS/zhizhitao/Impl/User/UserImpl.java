package GTS.zhizhitao.Impl.User;

import GTS.zhizhitao.DAO.UserDAO;
import GTS.zhizhitao.DTO.UserDTO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserImpl implements UserDAO {
    //这两个定义的是构造方法，用于创建UserImpl对象时传入数据库连接，由下面的UserImpl(conn)方法调用
    private Connection conn;
    private PreparedStatement pstmt; // 预编译的SQL语句对象
    /**
     * 如果想要使用数据库进行原子性操作，就必须提供Connection接口对象
     * 另外，由于开发之中业务层需要调用数据层，所以数据库的连接与关闭操作也应该由业务层完成
     */
    public UserImpl(Connection conn)  {// 构造方法，用于创建UserImpl对象时传入数据库连接
        this.conn = conn;
    }
    /**
     * 实现数据的增加操作,增加一个用户信息
     * @param user 要增加的用户信息
     * @return 增加成功返回用户编号，否则返回-1
     * @throws Exception SQL执行异常
     */
    @Override
    public int doCreate(UserDTO user) throws Exception {
        String sql = "INSERT INTO user (name, user_tel, user_region, user_name, user_password, user_avatar) VALUES (?, ?, ?, ?, ?, ?)";
        this.pstmt = this.conn.prepareStatement(sql);
        this.pstmt.setString(1, user.getName()); 
        this.pstmt.setString(2, user.getUser_tel()); 
        this.pstmt.setString(3, user.getUser_region()); 
        this.pstmt.setString(4, user.getUser_name());
        this.pstmt.setString(5, user.getUser_password()); 
        this.pstmt.setString(6, user.getUser_avatar()); 
        //executeUpdate()方法用于执行SQL语句，返回影响的行数，如果影响的行数大于0，则说明插入成功,相当于数据库更新操作
        if(this.pstmt.executeUpdate() > 0) {
            sql = "SELECT LAST_INSERT_ID() FROM user"; 
            this.pstmt = this.conn.prepareStatement(sql);
            ResultSet rs = this.pstmt.executeQuery(); 
            if(rs.next()) { 
                return rs.getInt(1); 
            } else { 
                return -1; 
            }
        } else { 
            return -1;
        }
    }

    @Override
    public boolean doFind(UserDTO user) throws Exception {
        String sql = "SELECT * FROM user WHERE user_id = ?";
        this.pstmt = this.conn.prepareStatement(sql);
        this.pstmt.setString(1, user.getUser_name()); 
        return false;
    }

    @Override
    public boolean doRemove(UserDTO user) throws Exception {
        //if语句应该是用在多数据删除的情况，这里只删除一个数据，所以不需要if语句
        String sql = "DELETE FROM user WHERE user_id = ?";
        this.pstmt = this.conn.prepareStatement(sql);
        this.pstmt.setInt(1, user.getUser_id()); 
        return this.pstmt.executeUpdate()==1;
    }

    @Override
    public boolean doUpdate(UserDTO user) throws Exception {
        String sql = "UPDATE user SET name = ?, user_tel = ?, user_region = ?, user_name = ?, user_password = ?, user_avatar = ? ,user_point = ?,user_CCE = ? WHERE user_id = ?";
        this.pstmt = this.conn.prepareStatement(sql);
        this.pstmt.setString(1, user.getName());
        this.pstmt.setString(2, user.getUser_tel());
        this.pstmt.setString(3, user.getUser_region());
        this.pstmt.setString(4, user.getUser_name());
        this.pstmt.setString(5, user.getUser_password());
        this.pstmt.setString(6, user.getUser_avatar());
        this.pstmt.setInt(7, user.getUser_point());
        this.pstmt.setDouble(8, user.getUser_CCE());
        this.pstmt.setInt(9, user.getUser_id());
        return this.pstmt.executeUpdate() > 0;
    }

    @Override
    public UserDTO findByUser_id(Integer user_id) throws Exception {
        UserDTO user = null; // 定义一个UserDTO对象，用于存储查询到的用户信息
        String sql = "SELECT * FROM user WHERE user_id =?";
        this.pstmt = this.conn.prepareStatement(sql);
        this.pstmt.setInt(1, user_id);
        ResultSet rs = this.pstmt.executeQuery();
        if (rs.next()) {
            user = new UserDTO();
            user.setName(rs.getString("name")); //
            user.setUser_tel(rs.getString("user_tel"));
            user.setUser_region(rs.getString("user_region"));
            user.setUser_name(rs.getString("user_name"));
            user.setUser_password(rs.getString("user_password"));
            user.setUser_id(rs.getInt("user_id"));
            user.setUser_avatar(rs.getString("user_avatar"));
            user.setUser_point(rs.getInt("user_point"));
            user.setUser_CCE(rs.getDouble("user_CCE"));
        }
        return user; // 返回查询到的用户信息，如果没有查询到则返回null
    }

    @Override
    public UserDTO findByUser_name(String user_name) throws Exception {
        UserDTO user = null; // 定义一个UserDTO对象，用于存储查询到的用户信息
        String sql = "SELECT * FROM user WHERE user_name =?";
        this.pstmt = this.conn.prepareStatement(sql);
        this.pstmt.setString(1, user_name);
        ResultSet rs = this.pstmt.executeQuery();
        if (rs.next()) {
            user = new UserDTO();
            user.setName(rs.getString("name")); //
            user.setUser_tel(rs.getString("user_tel"));
            user.setUser_region(rs.getString("user_region"));
            user.setUser_name(rs.getString("user_name"));
            user.setUser_password(rs.getString("user_password"));
            user.setUser_id(rs.getInt("user_id"));

            return user; // 返回查询到的用户信息，如果没有查询到则返回null
        }
        return null;
    }

    @Override
    public List<UserDTO> findByuser_CCE() throws Exception {
        String sql = "SELECT * FROM user ORDER BY user_CCE DESC limit 10";  // 按照碳减排量降序排列（从大到小）
        this.pstmt = this.conn.prepareStatement(sql);
        ResultSet rs = this.pstmt.executeQuery();

        List<UserDTO> userList = new ArrayList<>();

        while (rs.next()) {
            UserDTO user = new UserDTO();
            user.setUser_id(rs.getInt("user_id"));
            user.setName(rs.getString("name"));
            user.setUser_tel(rs.getString("user_tel"));
            user.setUser_region(rs.getString("user_region"));
            user.setUser_name(rs.getString("user_name"));
            user.setUser_avatar(rs.getString("user_avatar"));
            user.setUser_point(rs.getInt("user_point"));
            user.setUser_CCE(rs.getDouble("user_CCE"));
            userList.add(user);
        }
        return userList;

    }
    
}
   

    

    



















    

 

