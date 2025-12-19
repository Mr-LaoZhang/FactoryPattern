package GTS.zhizhitao.DTO;
//DAO设计模式中DTO类
public class UserDTO {
    // 用户表User：
    // 1.姓名name
    // 2.联系方式user_tel
    // 3.所在地区user_region
    // 4.用户名user_name2
    // 5.密码user_password
    // 6.用户编号user_id
    // 7.用户头像user_avatar
    // 8.用户积分user_point
    // 9.
    private String name;
    private String user_tel;
    private String user_region;
    private String user_name;
    private String user_password;
    private Integer user_id;
    private String user_avatar;
    private Integer user_point;
    private Double user_CCE;

    public UserDTO() {
        
    }
    public UserDTO(String name, String user_tel, String user_region, String user_name, String user_password, Integer user_id, String user_avatar, Integer user_point, Double user_CCE) {
        this.name = name;
        this.user_tel = user_tel;
        this.user_region = user_region;
        this.user_name = user_name;
        this.user_password = user_password;
        this.user_id = user_id;
        this.user_avatar = user_avatar;
        this.user_point = user_point;
        this.user_CCE = user_CCE;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getUser_tel() {
        return user_tel;
    }
    public void setUser_tel(String user_tel) {
        this.user_tel = user_tel;
    }
    public String getUser_region() {
        return user_region;
    }
    public void setUser_region(String user_region) {
        this.user_region = user_region;
    }
    public String getUser_name() {
        return user_name;
    }
    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }
    public String getUser_password() {
        return user_password;
    }
    public void setUser_password(String user_password) {
        this.user_password = user_password;
    }
    public Integer getUser_id() {
        return user_id;
    }
    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }
    public String getUser_avatar() {
        return user_avatar;
    }
    public void setUser_avatar(String user_avatar) {
        this.user_avatar = user_avatar;
    }
    public Integer getUser_point() {
        return user_point;
    }
    public void setUser_point(Integer user_point) {
        this.user_point = user_point;
    }
    public Double getUser_CCE() {
        return user_CCE;
    }
    public void setUser_CCE(Double user_CCE) {
        this.user_CCE = user_CCE;
    }
    
    
}