package GTS.zhizhitao.DTO;

public class LocationDTO {
    private Integer location_id; // 地点编号
    private String location_name; // 地点名称
    private String location_next; // 下一个地点名称
    private double location_next_distance; // 距离下一个地点的距离

    public LocationDTO() {
        
    }
    public LocationDTO(Integer location_id, String location_name, String location_next, Double location_next_distance) {
        this.location_id = location_id;
        this.location_name = location_name;
        this.location_next = location_next;
        this.location_next_distance = location_next_distance;
    }
    public Integer getLocation_id() {
        return location_id;
    }
    public void setLocation_id(Integer location_id) {
        this.location_id = location_id;
    }
    public String getLocation_name() {
        return location_name;
    }
    public void setLocation_name(String location_name) {
        this.location_name = location_name;
    }
    public String getLocation_next() {
        return location_next;
    }
    public void setLocation_next(String location_next) {
        this.location_next = location_next;
    }
    public double getLocation_next_distance() {
        return location_next_distance;
    }
    public void setLocation_next_distance(Double location_next_distance) {
        this.location_next_distance = location_next_distance;
    }
    
}
