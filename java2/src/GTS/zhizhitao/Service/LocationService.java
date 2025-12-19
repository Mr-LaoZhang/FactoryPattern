package GTS.zhizhitao.Service;

import GTS.zhizhitao.DTO.LocationDTO;
import java.util.List;

public interface LocationService {
    public List<LocationDTO> getAll() throws Exception;
}
