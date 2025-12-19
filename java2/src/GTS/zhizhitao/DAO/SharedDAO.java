package GTS.zhizhitao.DAO;

import java.util.List;

import GTS.zhizhitao.DTO.SharedDTO;

public interface SharedDAO extends IDAO<Integer,SharedDTO>{

    @Override
    default boolean doCreate(SharedDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doCreate'");
    }

    @Override
    default boolean doFind(SharedDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doFind'");
    }

    @Override
    default boolean doRemove(SharedDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doRemove'");
    }

    @Override
    default boolean doUpdate(SharedDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doUpdate'");
    }

    @Override
    default List<SharedDTO> findAll() throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    default SharedDTO findByVo_id(Integer vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByVo_id'");
    }
    
}
