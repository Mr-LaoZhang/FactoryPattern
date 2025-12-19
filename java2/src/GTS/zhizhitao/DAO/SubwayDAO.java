package GTS.zhizhitao.DAO;
import java.util.List;

import GTS.zhizhitao.DTO.SubwayDTO;

public interface SubwayDAO extends IDAO<Integer,SubwayDTO> {

    @Override
    default boolean doCreate(SubwayDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doCreate'");
    }

    @Override
    default boolean doFind(SubwayDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doFind'");
    }

    @Override
    default boolean doRemove(SubwayDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doRemove'");
    }

    @Override
    default boolean doUpdate(SubwayDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doUpdate'");
    }

    @Override
    default List<SubwayDTO> findAll() throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    default SubwayDTO findByVo_id(Integer vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByVo_id'");
    }
    
}
