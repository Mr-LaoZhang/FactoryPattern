package GTS.zhizhitao.DAO;

import java.util.List;
/**
 * 定义DAO接口标准，基本功能包括：增加，修改，删除，查询，根据编号查询，查询所有
 * @author zhangzhitao
 * @param <K> 表示要操作的表的主键类型，一般为Integer类型
 * @param <V> 表示要操作的表的实体类型，一般为DTO类型
 *
 */
public interface IDAO<K,V>{
        /**
     * 实现数据的增加操作,增加一个记录信息
     * @param  vo 要增加的信息
     * @return 增加成功返回true，否则返回false
     * @throws Exception SQL执行异常
     */
    public boolean doCreate(V vo) throws Exception;
    /**
     * 实现数据的修改操作,根据编号修改信息
     * @param  vo 要修改的信息
     * @return 修改成功返回true，否则返回false
     * @throws Exception SQL执行异常
     */
    public boolean doUpdate(V vo) throws Exception; 
    /**
     * 实现数据的删除操作,根据编号删除信息
     * @param vo 要删除的编号
     * @return  删除成功返回true，否则返回false
     * @throws Exception SQL执行异常
     */
    public boolean doRemove(V vo) throws Exception;
    /**
     * 实现数据的查询操作,根据编号查询信息
     * @param vo 要查询的编号
     * @return  查询成功返回true，否则返回false
     * @throws Exception SQL执行异常
     */
    public boolean doFind(V vo) throws Exception;
    /**
     * 实现数据的查询操作,查询一个数据的信息
     * @param vo 要查询的用户编号
     * @return  如果查询成功返回所有数据信息的Set集合，否则返回null
     * @throws Exception SQL执行异常
     */
    public V findByVo_id(Integer vo) throws Exception;
    /**
     * 实现数据的查询操作,查询所有数据的信息
     * @param
     * @return  如果查询成功返回所有数据信息的Set集合，否则返回null
     * @throws Exception SQL执行异常
     */
    public List<V> findAll() throws Exception;
}
