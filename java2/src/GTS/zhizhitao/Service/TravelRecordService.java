package GTS.zhizhitao.Service;

import GTS.zhizhitao.DTO.TravelRecordDTO;
import java.util.List;
public interface TravelRecordService {
    public boolean add(TravelRecordDTO vo) throws Exception;
    public List<TravelRecordDTO> findByUserId(Integer user_id) throws Exception;
}
