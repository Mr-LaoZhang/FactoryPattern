package GTS.zhizhitao.DAO;

import java.util.List;

import GTS.zhizhitao.DTO.BusDTO;

public interface BusDAO extends IDAO<Integer,BusDTO>  {

    @Override
    default boolean doCreate(BusDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doCreate'");
    }

    @Override
    default boolean doFind(BusDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doFind'");
    }

    @Override
    default boolean doRemove(BusDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doRemove'");
    }

    @Override
    default boolean doUpdate(BusDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doUpdate'");
    }

    @Override
    default BusDTO findByVo_id(Integer vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByVo_id'");
    }

    @Override
    default List<BusDTO> findAll() throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }
    
}
