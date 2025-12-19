package GTS.zhizhitao.Service;

import GTS.zhizhitao.DTO.UserDTO;

import java.util.List;

/**
 * 业务逻辑层的接口类，用于定义业务逻辑层的方法
 * 业务逻辑层的方法需要调用DAO层的方法，实现业务逻辑的处理
 */
public interface UserService {
    /**
     * 实现用户数据的增加操作，本次操作要调用UserDAO接口的如下方法
     * 需要调用UserDAO.findByUser_id()方法，判断用户编号是否已经存在
     * 如果存在，则不能增加用户信息，返回false
     * 如果不存在，则调用UserDAO.doCreate()方法，增加用户信息，返回操作结果
     * @param user 包含了要增加的用户信息的UserDTO对象
     * @return 增加成功返回true，否则返回false
     * @throws Exception SQL执行异常
     */
    public int add(UserDTO user) throws Exception;
    /**
     * 实现用户数据的修改操作，本次操作要调用UserDAO.doUpdate()方法,本次修改内容属于全部内容的修改
     * @param user 包含了要修改的用户信息的UserDTO对象
     * @return 修改成功返回true，否则返回false
     * @throws Exception SQL执行异常
     */
    public boolean Update (UserDTO user) throws Exception;
    /**
     * 实现用户数据的删除操作，本次操作要调用UserDAO.doRemove()方法
     * @param user 包含了要删除的用户信息的UserDTO对象,没有重复数据
     * @return 删除成功返回true，否则返回false
     * @throws Exception
     */
    public boolean delete (UserDTO user) throws Exception;
    /**
     * 实现用户数据的查询操作，本次操作要调用UserDAO.findbyUser_id()方法
     * @param user 包含了要查询的用户信息的UserDTO对象,没有重复数据
     * @return 查询成功返回用户信息的UserDTO对象，否则返回null
     * @throws Exception SQL执行异常
     */
    public UserDTO getByID(int user) throws Exception;
    public UserDTO getByName(String user) throws Exception;
    List<UserDTO> findByuser_CCE() throws Exception;

}
