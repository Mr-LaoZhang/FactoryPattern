package GTS.zhizhitao.DAO;

import java.util.List;

import GTS.zhizhitao.DTO.InformationDTO;

public interface InformationDAO extends IDAO<Integer,InformationDTO>{

    @Override
    default boolean doCreate(InformationDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doCreate'");
    }

    @Override
    default boolean doFind(InformationDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doFind'");
    }

    @Override
    default boolean doRemove(InformationDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doRemove'");
    }

    @Override
    default boolean doUpdate(InformationDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doUpdate'");
    }

    @Override
    default List<InformationDTO> findAll() throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    default InformationDTO findByVo_id(Integer vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByVo_id'");
    }
    
}
