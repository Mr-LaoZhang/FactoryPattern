package GTS.zhizhitao.DTO;

public class SharedDTO {
//     1. shared_id INT 
//  2. shared_tool_type bike or vehicle
//  3. shared_place
// 4. shared_state
// 5. shared_available_count
private int shared_id;
private String shared_tool_type;
private String shared_place;
private String shared_state;
private int shared_available_count;

public SharedDTO() {
}
public SharedDTO(int shared_id, String shared_tool_type, String shared_place, String shared_state, int shared_available_count) {
    this.shared_id = shared_id;
    this.shared_tool_type = shared_tool_type;
    this.shared_place = shared_place;
    this.shared_state = shared_state;
    this.shared_available_count = shared_available_count;
}
public int getShared_id() {
    return shared_id;
}
public void setShared_id(int shared_id) {
    this.shared_id = shared_id;
}
public String getShared_tool_type() {
    return shared_tool_type;
}
public void setShared_tool_type(String shared_tool_type) {
    this.shared_tool_type = shared_tool_type;
}
public String getShared_place() {
    return shared_place;
}
public void setShared_place(String shared_place) {
    this.shared_place = shared_place;
}
public String getShared_state() {
    return shared_state;
}
public void setShared_state(String shared_state) {
    this.shared_state = shared_state;
}
public int getShared_available_count() {
    return shared_available_count;
}
public void setShared_available_count(int shared_available_count) {
    this.shared_available_count = shared_available_count;
}
}
