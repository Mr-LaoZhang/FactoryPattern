package GTS.Component;

import javax.swing.*;

import GTS.zhizhitao.DTO.UserDTO;
import GTS.zhizhitao.DTO.BusDTO;
import GTS.zhizhitao.DTO.SharedDTO;
import GTS.zhizhitao.DTO.SubwayDTO;
import GTS.zhizhitao.DTO.TravelRecordDTO;
import GTS.zhizhitao.DTO.LocationDTO;
import GTS.zhizhitao.Factory.Bus.BusServiceFactory;
import GTS.zhizhitao.Factory.Shared.SharedServiceFactory;
import GTS.zhizhitao.Factory.Subway.SubwayServiceFactory;
import GTS.zhizhitao.Factory.TravelRecord.TravelRecordServiceFactory;
import GTS.zhizhitao.Factory.Location.LocationServiceFactory;
import GTS.zhizhitao.Factory.User.ServiceFactory;

import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.HashMap;
import java.util.Comparator;
import java.time.format.DateTimeFormatter;

public class TravelComponent {
    private JButton subwayButton; // 地铁按钮
    private JButton busButton; // 公交车按钮
    private JButton shareButton; // 共享工具按钮
    private JButton startButton; // 开始出行按钮
    private JTextArea travelInfoArea; // 显示交通信息的区域
    private JPanel panel;
    private UserDTO UserDTO; // 存储用户信息的对象

    private JPanel buttonAreaPanel; // 放置按钮区域的面板

    private JComboBox<String> startComboBox; // 起点下拉框
    private JComboBox<String> endComboBox; // 终点下拉框
    private JComboBox<String> transportComboBox; // 出行方式下拉框
    private JButton returnButton; // 返回按钮
    private JButton confirmButton; // 确认出行按钮
    private JPanel recordPanel; // 出行记录界面的面板

    public TravelComponent(UserDTO userDTO) {
        this.UserDTO = userDTO;
        init();
        addComponent();
        addActionListener();
    }

    public void init() {
        panel = new JPanel();
    }

    // 出行界面组件
    public void addComponent() {
        // 创建一个面板显示出行信息
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.white);

        // 创建一个文本区域来显示交通信息
        travelInfoArea = new JTextArea(10, 10); // 初始大小为 10 行 30 列
        travelInfoArea.setEditable(false);

        subwayButton = new JButton("地铁");
        busButton = new JButton("公交车");
        shareButton = new JButton("共享工具");
        startButton = new JButton("开始出行");

        // 创建一个面板来放置三个交通按钮
        JPanel transportButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        transportButtonPanel.add(subwayButton);
        transportButtonPanel.add(busButton);
        transportButtonPanel.add(shareButton);
        transportButtonPanel.setBackground(Color.GREEN); // 设置面板的背景颜色

        // 放置按钮区域
        buttonAreaPanel = new JPanel(new BorderLayout());
        buttonAreaPanel.add(transportButtonPanel, BorderLayout.NORTH);
        buttonAreaPanel.add(startButton, BorderLayout.SOUTH);

        // 出行记录存储界面
        startComboBox = new JComboBox<>(new String[] { "A", "B", "C", "D", "E", "F", "G" }); // 起点下拉框
        endComboBox = new JComboBox<>(new String[] { "A", "B", "C", "D", "E", "F", "G" }); // 终点下拉框
        transportComboBox = new JComboBox<>(new String[] { "Subway", "Bus", "Shared" }); // 出行方式下拉框
        returnButton = new JButton("返回"); // 返回按钮
        confirmButton = new JButton("确认出行"); // 确认出行按钮

        // 创建一个面板来放置出行记录界面的组件
        recordPanel = new JPanel(new GridLayout(5, 2, 10, 10)); // 5 行 2 列，水平和垂直间距为 10
        recordPanel.add(new JLabel("起点:"));
        recordPanel.add(startComboBox);
        recordPanel.add(new JLabel("终点:"));
        recordPanel.add(endComboBox);
        recordPanel.add(new JLabel("出行方式:"));
        recordPanel.add(transportComboBox);
        recordPanel.add(returnButton);
        recordPanel.add(confirmButton);
        recordPanel.setBackground(Color.white);

        // 将按钮区域面板和文本区域添加到主面板中
        panel.add(buttonAreaPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(travelInfoArea), BorderLayout.CENTER);
    }

    // 主界面获取出行面板
    public JPanel getPanel() {
        return panel;
    }

    // 积分的计算
    public int calculatePoints(String type, double distance) {
        int point = 0;
        if (type.equals("Subway")) { // 如果出行方式是地铁,一公里积分为5
            point = (int) (distance * 5);
        } else if (type.equals("Bus")) { // 如果出行方式是公交车,一公里积分为2
            point = (int) (distance * 2);
        } else if (type.equals("Shared")) { // 如果出行方式是共享工具,一公里积分为1
            point = (int) (distance * 1);
        }
        return point;
    }

    /**
     * 使用 Dijkstra 算法计算图中从起点到终点的最短路径。
     * 
     * @param locationList 包含节点和边的列表，每个元素是一个 LocationDTO 对象。
     * @param start        起点的节点名称。
     * @param end          终点的节点名称。
     * @return 从起点到终点的最短路径距离，如果没有路径则返回 Double.MAX_VALUE。
     */
    // 形参是LocationDTO的列表，然后转换为Map<String, Map<String, Integer>> graph
    private double dijkstra(List<LocationDTO> locationList, String start, String end) {
        // 构建无向图，确保用户可以在每个地点之间双向行驶
        /**
         * 这里的Map<String, Map<String, Integer>> graph是一个嵌套的Map，
         * 外层Map的键是起点的名称，值是一个Map，这个Map的键是终点的名称，值是从起点到终点的距离。
         * 例如，如果有两个地点A和B，它们之间的距离是10，那么graph的结构可能是这样的：
         * { "A": { "B": 10 }, "B": { "A": 10 } }
         */
        Map<String, Map<String, Double>> graph = new HashMap<>();
        for (LocationDTO location : locationList) {
            String from = location.getLocation_name();
            String to = location.getLocation_next();
            double distance = location.getLocation_next_distance();
            /**
             * computeIfAbsent() - 如果指定的键没有映射到任何值，该方法将使用指定的函数计算一个新值。然后将新值与键关联。
             * computeIfAbsent()的语法：
             * default V computeIfAbsent(K key, Function<? super K, ? extends V>
             * mappingFunction)
             */
            // 添加正向边
            graph.computeIfAbsent(from, k -> new HashMap<>()).put(to, distance);
            // 添加反向边
            graph.computeIfAbsent(to, k -> new HashMap<>()).put(from, distance);
        }

        // 这里记录从起点到每个节点的最短距离，每次获取到这个节点的最短距离，更新这个距离
        Map<String, Double> Shortest = new HashMap<>();
        /**
         * 更新路径的方法，即选取一个最小的当前点到下一个没有访问的点的距离
         * comparingDouble ： Comparator 类的一个静态方法，用于创建一个基于 double 类型属性的比较器。
         * n -> n.distance ：这是一个 Lambda 表达式，用于指定比较的属性。 n 代表 Node 类的一个对象， n.distance
         * 表示该对象的 distance 属性。
         * 这个比较器会根据 Node 对象的 distance 属性对优先队列中的元素进行排序，使得 distance 最小的元素总是位于队列的头部。
         */
        PriorityQueue<Node> priorityQueue = new PriorityQueue<>(Comparator.comparingDouble(n -> n.distance));
        // 初始值为 Double.MAX_VALUE 表示无穷大，初始化Shortest
        for (String node : graph.keySet()) {
            // graph.keySet() 方法返回一个包含外层 Map 所有键的 Set 集合，循环会依次将集合中的每个键赋值给变量 node 。
            // graph是一个由七个顶点，十条边的无向图，所以这里返回七个值，也就是七个地点，然后将这七个地点作为键，将值设置为 Double.MAX_VALUE。
            Shortest.put(node, Double.MAX_VALUE);
            // 此时Shortest的结构是这样的： { "A": Double.MAX_VALUE, ...... }
        }
        // 起点的距离设置为 0
        Shortest.put(start, 0.0);// 这里使用put方法，因为put方法会返回旧值，如果旧值为null，则返回null
        // 将起点节点加入优先队列 priorityQueue 中，以便后续从起点开始扩展搜索最短路径。
        priorityQueue.offer(new Node(start, 0.0));// 这里不用add方法，因为add方法会抛出异常，offer方法不会抛出异常，而是返回false
        // 此时priorityQueue的结构是这样的：
        // { "A": 0.0 }，只有一个元素，即起点节点。
        // 当优先队列不为空时，继续处理节点
        while (!priorityQueue.isEmpty()) {// 这里使用isEmpty方法，因为isEmpty方法会返回一个boolean值，true表示队列为空，false表示队列不为空。
            // !priorityQueue.isEmpty()的意思是：当priorityQueue不为空时，isEmpty()方法返回false，!false的结果是true，所以while循环会继续执行。
            // 一直循环到队列为空，即所有节点都被处理完。
            // 从优先队列中取出距离最小的节点
            Node current = priorityQueue.poll();// poll() 方法返回队列的头部元素，并将其从队列中删除。如果队列为空，则返回 null。
            // 第一次循环时，current是起点节点，即 { "A": 0.0 }。
            // 当前节点的名称
            String currentNode = current.node;
            // 当前节点到起点的距离
            double currentDistance = current.distance;
            // 检查 Shortest.get(currentNode) 是否为 null
            Double recordedDistance = Shortest.get(currentNode);// recordedDistance用于存储从起点到当前节点的最短距离。
            if (recordedDistance == null) {// 如果 recordedDistance 为 null，说明当前节点还没有被访问过，跳过当前循环，继续处理下一个节点。
                continue;
            }
            if (currentDistance > recordedDistance) {
                // 如果 currentDistance 大于
                // recordedDistance，说明当前节点的距离已经大于从起点到当前节点的最短距离，跳过当前循环，继续处理下一个节点。
                continue;
            }
            if (currentNode.equals(end)) {
                // 如果当前节点是终点，返回最短距离
                return currentDistance;
            }
            // 第一次循环时，recordedDistance是起点节点的距离，即 0.0，以上三个条件都不满足，所以会执行下面的代码。
            // 获取当前节点的邻居节点及其距离
            Map<String, Double> neighbors = graph.get(currentNode);// neighbors用于存储当前节点的邻居节点及其距离。
            // 上面的graph.get(currentNode)为什么能获取到邻居节点及其距离？
            // 因为graph是一个Map<String, Map<String,
            // Double>>类型的变量，它的键是节点的名称，值是一个Map，这个Map的键是邻居节点的名称，值是从当前节点到邻居节点的距离。
            // 例如，如果有两个地点A和B，它们之间的距离是10，那么graph的结构可能是这样的：
            // { "A": { "B": 10 }, "B": { "A": 10 } }
            // 当currentNode为"A"时，graph.get(currentNode)返回一个Map，这个Map的键是"B"，值是10。B就是A的邻居节点
            // 当currentNode为"B"时，graph.get(currentNode)返回一个Map，这个Map的键是"A"，值是10。A就是B的邻居节点
            // graph是一个无向图，所以会把和当前节点相邻的节点都放到这个Map中。
            // 所以neighbors就是一个Map，这个Map的键是邻居节点的名称，值是从当前节点到邻居节点的距离。
            if (neighbors != null) {
                // 遍历当前节点的所有邻居节点
                for (Map.Entry<String, Double> neighbor : neighbors.entrySet()) {
                    // 邻居节点的名称
                    String nextNode = neighbor.getKey();
                    // 从当前节点到邻居节点的距离
                    double edgeDistance = neighbor.getValue();
                    // 从起点经过当前节点到邻居节点的新距离
                    double newDistance = currentDistance + edgeDistance;
                    // 如果新距离小于已记录的最短距离，更新最短距离并将邻居节点加入优先队列
                    if (newDistance < Shortest.get(nextNode)) {
                        Shortest.put(nextNode, newDistance);// put() 方法用于将键值对添加到 Map 中。如果键已经存在，则更新对应的值。
                        priorityQueue.offer(new Node(nextNode, newDistance));
                        // 执行过循环一次后，Shortest的结构是这样的： { "A": 0.0, "B": 5.0
                        // ,"C":7......}，意思是A到A的最短距离是0，A到B的最短距离是10
                        // priorityQueue原本的起点A哪去了？A在哪被删除了？
                        // 回到循环的第一代码。
                        // priorityQueue的结构是这样的： { "B": 5.0, "C": 7......}，意思是B到A的最短距离是10，C到A的最短距离是7
                    }
                    // 第二次循环开始，poll()方法返回的是B，保留了C，再次循环时，poll()方法返回的是C，保留了D，以此类推。
                }
            }
        }
        // 如果没有找到从起点到终点的路径，返回无穷大
        return Double.MAX_VALUE;
    }

    /**
     * 辅助类，用于存储节点名称和从起点到该节点的距离。
     */
    private static class Node {
        // 节点的名称
        String node;
        // 从起点到该节点的距离
        double distance;

        /**
         * 构造函数，初始化节点名称和距离。
         * 
         * @param node     节点的名称。
         * @param distance 从起点到该节点的距离。
         */
        Node(String node, double distance) {
            this.node = node;
            this.distance = distance;
        }
    }

    // 添加事件监听器
    public void addActionListener() {
        busButton.addActionListener(evt -> {
            try {
                List<BusDTO> busList = BusServiceFactory.getBusServiceInstance().getAll();
                travelInfoArea.setText(""); // 清空文本区域
                for (BusDTO bus : busList) {
                    travelInfoArea.append("公交名称: " + bus.getBus_stop_name() + "\n"); // 显示公交车的站点名称
                    travelInfoArea.append("公交运行时间: " + bus.getBus_time() + "\n"); // 显示公交车的运行时间
                    travelInfoArea.append("公交行驶路线: " + bus.getBus_driving() + "\n"); // 显示公交车的行驶路线
                    travelInfoArea.append("------------------------\n"); // 分隔符
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "获取公交车信息失败", "错误", JOptionPane.ERROR_MESSAGE); // 显示错误信息
            }
        });
        // 添加地铁按钮的事件监听器，当点击按钮时，显示地铁的信息
        subwayButton.addActionListener(evt -> {
            try {
                List<SubwayDTO> subwayList = SubwayServiceFactory.getSubwayServiceInstance().getAll();
                travelInfoArea.setText(""); // 清空文本区域
                for (SubwayDTO subway : subwayList) {
                    // travelInfoArea.append("Subway ID: " + subway.getSubway_id() + "\n"); //
                    // 显示地铁的ID
                    travelInfoArea.append("地铁名称: " + subway.getSubway_name() + "\n"); // 显示地铁的站点名称
                    travelInfoArea.append("地铁运行时间: " + subway.getSubway_time() + "\n"); // 显示地铁的运行时间
                    travelInfoArea.append("地铁行驶路线: " + subway.getSubway_driving() + "\n"); // 显示地铁的行驶路线
                    travelInfoArea.append("------------------------\n"); // 分隔符
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "获取地铁信息失败", "错误", JOptionPane.ERROR_MESSAGE); // 显示错误信息
            }
        });
        // 添加共享工具按钮的事件监听器，当点击按钮时，显示共享工具的信息
        shareButton.addActionListener(evt -> {
            try {
                List<SharedDTO> sharedList = SharedServiceFactory.getSharedServiceInstance().getAll();
                travelInfoArea.setText(""); // 清空文本区域
                for (SharedDTO shared : sharedList) {
                    travelInfoArea.append("共享交通工具: " + shared.getShared_tool_type() + "\n"); // 显示共享工具的类型
                    travelInfoArea.append("共享交通工具位置: " + shared.getShared_place() + "\n"); // 显示共享工具的地点
                    travelInfoArea.append("共享交通工具地点: " + shared.getShared_state() + "\n"); // 显示共享工具的状态
                    travelInfoArea.append("可用共享交通工具数量: " + shared.getShared_available_count() + "\n"); // 显示共享工具的可用数量
                    travelInfoArea.append("------------------------\n"); // 分隔符
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "获取共享工具信息失败", "错误", JOptionPane.ERROR_MESSAGE); // 显示错误信息
            }
        });
        // 添加开始出行按钮的事件监听器，当点击按钮时，跳转出行记录界面
        startButton.addActionListener(evt -> {
            panel.removeAll(); // 移除所有组件
            panel.add(recordPanel, BorderLayout.CENTER); // 添加出行记录界面的面板
            panel.revalidate(); // 重新验证布局
            panel.repaint(); // 重新绘制组件
        });
        // 添加返回按钮的事件监听器，当点击按钮时，返回出行首界面
        returnButton.addActionListener(evt -> {
            panel.removeAll(); // 移除所有组件
            panel.add(buttonAreaPanel, BorderLayout.NORTH);
            panel.add(new JScrollPane(travelInfoArea), BorderLayout.CENTER); // 添加文本区域
            panel.revalidate(); // 重新验证布局
            panel.repaint(); // 重新绘制组件
        });
        /**
         * //添加确认出行按钮的事件监听器，点击按钮时，存储出行记录
         * 存储出行记录时，获取当前时间，并计算起点到终点的最短距离，并根据出行方式和距离计算出碳减排量。
         * 计算碳减排的方法在calculateCarbonEmission方法中实现。
         * 然后将出行记录存储到数据库中，存储成功后，弹出提示框，提示出行记录存储成功
         */
        confirmButton.addActionListener(evt -> {
            // 获取起点和终点的名称，以及出行方式的名称
            String start = (String) startComboBox.getSelectedItem(); // 获取起点的名称
            String end = (String) endComboBox.getSelectedItem(); // 获取终点的名称
            String transport = (String) transportComboBox.getSelectedItem(); // 获取出行方式的名称
            // 获取当前时间，时间格式为yyyy-MM-dd HH:mm:ss
            String time = java.time.LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            try {
                // 调用服务层方法获取所有地点的信息
                List<LocationDTO> locationList = LocationServiceFactory.getLocationServiceInstance().getAll();
                // 使用 Dijkstra 算法计算最短路径
                double shortestDistance = dijkstra(locationList, start, end);
                if (shortestDistance == Double.MAX_VALUE) {
                    JOptionPane.showMessageDialog(null, "未找到从 " + start + " 到 " + end + " 的路径", "错误",JOptionPane.ERROR_MESSAGE);
                    return;
                }
                // 存储出行记录
                TravelRecordDTO travelRecordDTO = new TravelRecordDTO(); // 创建出行记录对象
                travelRecordDTO.setUser_id(UserDTO.getUser_id()); // 设置用户ID
                travelRecordDTO.setTravel_time(time); // 设置出行时间
                travelRecordDTO.setTravel_type(transport); // 设置出行方式
                travelRecordDTO.setTravel_start(start); // 设置起始地点
                travelRecordDTO.setTravel_end(end); // 设置终点地点
                travelRecordDTO.setTravel_distance(shortestDistance); // 设置距离
                //TODO 设置碳排放量
                travelRecordDTO.setTravel_emission(CountTrave_emission(transport,shortestDistance));
                UserDTO.setUser_point(UserDTO.getUser_point() + calculatePoints(transport, shortestDistance));
                UserDTO.setUser_CCE(UserDTO.getUser_CCE() + CountTrave_emission(transport,shortestDistance));
                // 调用服务层方法存储数据
                TravelRecordServiceFactory.getTravelRecordServiceInstance().add(travelRecordDTO);
                // 调用服务层方法更新用户信息
                ServiceFactory.getUserServiceInstance().Update(UserDTO);
                JOptionPane.showMessageDialog(null, "出行记录存储成功", "提示", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "获取地点信息失败或存储记录失败: " + e.getMessage(), "错误",
                        JOptionPane.ERROR_MESSAGE); // 显示错误信息
            }
        });
    }

    //TODO 计算碳减排量的方法
    private double CountTrave_emission(String transport,double shortestDistance)
    {
        double sum=0;
        try
        {
            if(transport.equals("Shared"))
            {
                sum=0.2*shortestDistance;
            }
            else if(transport.equals("Bus"))
            {
                sum=0.5*shortestDistance;
            }
            else if(transport.equals("Subway"))
            {
                sum=0.8*shortestDistance;
            }
            // 格式化结果为两位小数
            String formattedString = String.format("%.2f", sum);
            sum = Double.parseDouble(formattedString);
            return sum;

        }
        catch(Exception e)
        {
            return 0;
        }


    }
}
