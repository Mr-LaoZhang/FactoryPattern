package GTS.zhizhitao.DTO;

public class TravelRecordDTO {
    // 出行记录表TravelRecord：
    // 1.出行时间trave_time
    // 2.出行方式trave_type
    // 3.起始地点trave_start
    // 4.终点地点trave_end
    // 5.距离trave_distance
    // 6.碳排放量trave_emission
    // 7.出行编号trave_id
    // 8.用户编号user_id

    private String travel_time;
    private String travel_type;
    private String travel_start;
    private String travel_end;
    private double travel_distance;
    private double travel_emission;
    private Integer travel_id;
    private Integer user_id;

    public TravelRecordDTO() {
        
    }
    public TravelRecordDTO(String travel_time, String travel_type, String travel_start, String travel_end, Double travel_distance, Double travel_emission, Integer travel_id, Integer user_id) {
        this.travel_time = travel_time;
        this.travel_type = travel_type;
        this.travel_start = travel_start;
        this.travel_end = travel_end;
        this.travel_distance = travel_distance;
        this.travel_emission = travel_emission;
        this.travel_id = travel_id;
        this.user_id = user_id;
    }
    public String getTravel_time() {
        return travel_time;
    }
    public void setTravel_time(String travel_time) {
        this.travel_time = travel_time;
    }
    public String getTravel_type() {
        return travel_type;
    }
    public void setTravel_type(String travel_type) {
        this.travel_type = travel_type;
    }
    public String getTravel_start() {
        return travel_start;
    }
    public void setTravel_start(String travel_start) {
        this.travel_start = travel_start;
    }
    public String getTravel_end() {
        return travel_end;
    }
    public void setTravel_end(String travel_end) {
        this.travel_end = travel_end;
    }
    public Integer getTravel_id() {
        return travel_id;
    }
    public void setTravel_id(Integer travel_id) {
        this.travel_id = travel_id;
    }
    public Integer getUser_id() {
        return user_id;
    }
    public void setUser_id(Integer user_id) {
        this.user_id = user_id;
    }
    public double getTravel_distance() {
        return travel_distance;
    }
    public void setTravel_distance(double travel_distance) {
        this.travel_distance = travel_distance;
    }
    public double getTravel_emission() {
        return travel_emission;
    }
    public void setTravel_emission(double travel_emission) {
        this.travel_emission = travel_emission;
    }
    
    
    
}
