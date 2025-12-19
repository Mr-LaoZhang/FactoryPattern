package GTS.zhizhitao.DAO;
import java.util.List;

import GTS.zhizhitao.DTO.LocationDTO;

public interface LocationDAO  extends IDAO<Integer,LocationDTO>{

    @Override
    default boolean doCreate(LocationDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doCreate'");
    }

    @Override
    default boolean doFind(LocationDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doFind'");
    }

    @Override
    default boolean doRemove(LocationDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doRemove'");
    }

    @Override
    default boolean doUpdate(LocationDTO vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'doUpdate'");
    }

    @Override
    default List<LocationDTO> findAll() throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    default LocationDTO findByVo_id(Integer vo) throws Exception {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByVo_id'");
    }
    
}
