package GTS;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

//DatabaseConnection无条件提供数据库连接
public class DatabaseConnection {
    // 数据库连接信息，可根据实际情况修改
    private static final String URL = "jdbc:mysql://localhost:3306/greentravelsystem";
    private static final String USER = "laozhang";
    private static final String PASSWORD = "123456";

    private Connection conn;

    static {
        try {
            // 加载 MySQL 驱动
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("加载 MySQL 驱动失败，请检查驱动是否添加到项目中。");
            e.printStackTrace();
        }
    }

    // 构造函数，初始化数据库连接
    public DatabaseConnection() throws SQLException {
        this.conn = DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * 获取数据库连接
     * @return 数据库连接对象
     */
    public Connection getConnection() {
        return this.conn;
    }

    // 关闭数据库连接，确保Connection、Statement和ResultSet对象都被关闭，以释放资源
    public void closeAll(Statement stmt, ResultSet rs) throws SQLException {
        if(rs!=null) {
            rs.close();
        }
        if(stmt!=null) {
            stmt.close();
        }
        if(this.conn!=null) {
            this.conn.close();
        }
    }

    //封装执行 SQL 语句的逻辑，提供一个通用的方法来执行各种预编译的 SQL 语句。
    public int executeSQL(String preparedSql, Object[] param) throws ClassNotFoundException {
        PreparedStatement pstmt = null;
        ResultSet num = null;
        int rowCount = 0;
        /* 处理SQL,执行SQL */
        try {
            pstmt = this.conn.prepareStatement(preparedSql); // 得到PreparedStatement对象
            if (param != null) {
                for (int i = 0; i < param.length; i++) {
                    pstmt.setObject(i + 1, param[i]); // 为预编译sql设置参数
                }
            }
            num = pstmt.executeQuery(); // 执行SQL语句
            while (num.next()) {
                rowCount++;
            }
        } catch (SQLException e) {
            e.printStackTrace(); // 处理SQLException异常
        } finally {
            try {
                this.closeAll(pstmt, num);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return rowCount;
    }
}
