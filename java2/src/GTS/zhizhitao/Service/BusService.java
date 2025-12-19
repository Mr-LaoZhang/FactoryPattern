package GTS.zhizhitao.Service;

import GTS.zhizhitao.DTO.BusDTO;
import java.util.List;

public  interface BusService {
    /**
     * 实现查询所有公交信息的方法
     * @return 返回查询到的所有公交信息的列表
     * @throws Exception 抛出异常
     */
    public List<BusDTO> getAll () throws Exception;
}
