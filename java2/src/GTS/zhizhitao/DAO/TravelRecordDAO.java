package GTS.zhizhitao.DAO;
import GTS.zhizhitao.DTO.TravelRecordDTO;
import java.util.List;

public interface TravelRecordDAO extends IDAO<Integer,TravelRecordDTO>{

    @Override
    default boolean doCreate(TravelRecordDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doCreate'");
    }

    @Override
    default boolean doFind(TravelRecordDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doFind'");
    }

    @Override
    default boolean doRemove(TravelRecordDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doRemove'");
    }

    @Override
    default boolean doUpdate(TravelRecordDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doUpdate'");
    }

    @Override
    default List<TravelRecordDTO> findAll() throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    default TravelRecordDTO findByVo_id(Integer vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByVo_id'");
    }
    /**
     * 根据用户id查询该用户的所有旅行记录
     * @param user_id
     * @return List<TravelRecordDTO>
     * @throws Exception
     */
    public List<TravelRecordDTO> findByUserId(Integer user_id) throws Exception;
    

}
