package GTS.zhizhitao.DTO;

public class InformationDTO {
    // 资讯表Information
    // Info_id知识编号
    // Info_type知识类型（环保知识Environ_Info,政策法规资讯PAR_info)
    // Info_text内容
    private Integer Info_id;
    private String Info_type;
    private String Info_text;

    public InformationDTO() {

    }

    public InformationDTO(Integer Info_id, String Info_type, String Info_text) {
        this.Info_id = Info_id;
        this.Info_type = Info_type;
        this.Info_text = Info_text;
    }

    public Integer getInfo_id() {
        return Info_id;
    }

    public void setInfo_id(Integer info_id) {
        Info_id = info_id;
    }

    public String getInfo_type() {
        return Info_type;
    }

    public void setInfo_type(String info_type) {
        Info_type = info_type;
    }

    public String getInfo_text() {
        return Info_text;
    }

    public void setInfo_text(String info_text) {
        Info_text = info_text;
    }

}