package GTS.zhizhitao.DAO;
import GTS.zhizhitao.DTO.UserDTO;

import java.util.List;

//DAO设计模式中的接口类
public interface UserDAO {
    /**
     * 实现数据的增加操作,增加一个用户信息
     * @param user 要增加的用户信息
     * @return 增加成功返回用户编号，否则返回-1
     * @throws Exception SQL执行异常
     */
    public int doCreate(UserDTO user) throws Exception;
    /**
     * 实现数据的修改操作,根据用户编号修改用户信息
     * @param user 要修改的用户信息
     * @return 修改成功返回true，否则返回false
     * @throws Exception SQL执行异常
     */
    public boolean doUpdate(UserDTO user) throws Exception; 
    /**
     * 实现数据的删除操作,根据用户编号删除用户信息
     * @param user_id 要删除的用户编号
     * @return  删除成功返回true，否则返回false
     * @throws Exception SQL执行异常
     */
    public boolean doRemove(UserDTO user) throws Exception;
    /**
     * 实现数据的查询操作,根据用户编号查询用户信息
     * @param user_id 要查询的用户编号
     * @return  查询成功返回true，否则返回false
     * @throws Exception SQL执行异常
     */
    public boolean doFind(UserDTO user) throws Exception;
    /**
     * 实现数据的查询操作,查询所有用户信息
     * @param user_id 要查询的用户编号
     * @return  如果查询成功返回所有用户信息的Set集合，否则返回null
     * @throws Exception SQL执行异常
     */
    public UserDTO findByUser_id(Integer user_id) throws Exception;

    public UserDTO findByUser_name(String user_name) throws Exception;

    public List<UserDTO> findByuser_CCE() throws Exception;

}
