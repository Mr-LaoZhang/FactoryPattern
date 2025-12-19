package GTS.zhizhitao.DTO;

public class BusDTO {

    private String bus_stop_name;
    private String bus_time;
    private String bus_driving; 
    private int bus_id;
    public String getBus_stop_name() {
        return bus_stop_name;
    }
    public void setBus_stop_name(String bus_stop_name) {
        this.bus_stop_name = bus_stop_name;
    }
    public String getBus_time() {
        return bus_time;
    }
    public void setBus_time(String bus_time) {
        this.bus_time = bus_time;
    }
    public String getBus_driving() {
        return bus_driving;
    }
    public void setBus_driving(String bus_driving) {
        this.bus_driving = bus_driving;
    }
    public int getBus_id() {
        return bus_id;
    }
    public void setBus_id(int bus_id) {
        this.bus_id = bus_id;
    }
}
