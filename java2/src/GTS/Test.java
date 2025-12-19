package GTS;

import GTS.zhizhitao.DTO.UserDTO;
import GTS.zhizhitao.Factory.User.ServiceFactory;

/**
 * 测试类，用于测试算法
 */
public class Test {
//    private double dijkstra(List<LocationDTO> locationList, String start, String end) {
//        // 构建无向图
//        Map<String, Map<String, Integer>> graph = new HashMap<>();
//        for (LocationDTO location : locationList) {
//            String from = location.getLocation_name();
//            String to = location.getLocation_next();
//            double distance = location.getLocation_next_distance();
//            // 添加正向边
//            graph.computeIfAbsent(from, k -> new HashMap<>()).put(to, (int) distance);
//            // 添加反向边
//            graph.computeIfAbsent(to, k -> new HashMap<>()).put(from, (int) distance);
//        }
//
//        Map<String, Double> distances = new HashMap<>();
//        PriorityQueue<Node> priorityQueue = new PriorityQueue<>(Comparator.comparingDouble(n -> n.distance));
//
//        // 初始化所有节点的距离为无穷大
//        for (String node : graph.keySet()) {
//            distances.put(node, Double.MAX_VALUE);
//        }
//        // 起点的距离设置为 0
//        distances.put(start, 0.0);
//        // 将起点加入优先队列
//        priorityQueue.offer(new Node(start, 0.0));
//
//        while (!priorityQueue.isEmpty()) {
//            Node current = priorityQueue.poll();
//            String currentNode = current.node;
//            double currentDistance = current.distance;
//
//            // 检查 distances.get(currentNode) 是否为 null
//            Double recordedDistance = distances.get(currentNode);
//            if (recordedDistance == null) {
//                continue;
//            }
//
//            if (currentDistance > recordedDistance) {
//                continue;
//            }
//
//            if (currentNode.equals(end)) {
//                return currentDistance;
//            }
//
//            Map<String, Integer> neighbors = graph.get(currentNode);
//            if (neighbors != null) {
//                for (Map.Entry<String, Integer> neighbor : neighbors.entrySet()) {
//                    String nextNode = neighbor.getKey();
//                    int edgeDistance = neighbor.getValue();
//                    double newDistance = currentDistance + edgeDistance;
//
//                    Double nextRecordedDistance = distances.get(nextNode);
//                    if (nextRecordedDistance == null) {
//                        continue;
//                    }
//
//                    if (newDistance < nextRecordedDistance) {
//                        distances.put(nextNode, newDistance);
//                        priorityQueue.offer(new Node(nextNode, newDistance));
//                    }
//                }
//            }
//        }
//
//        return Double.MAX_VALUE;
//    }
//
//    /**
//     * 辅助类，用于存储节点名称和从起点到该节点的距离。
//     */
//    private static class Node {
//        // 节点的名称
//        String node;
//        // 从起点到该节点的距离
//        double distance;
//
//        /**
//         * 构造函数，初始化节点名称和距离。
//         *
//         * @param node     节点的名称。
//         * @param distance 从起点到该节点的距离。
//         */
//        Node(String node, double distance) {
//            this.node = node;
//            this.distance = distance;
//        }
//    }
//
//    public static void main(String[] args) {
//        List<LocationDTO> locationList = null;
//        try {
//            locationList = LocationServiceFactory.getLocationServiceInstance().getAll();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        Test test = new Test();
//        // 测试所有点之间的最短距离,包括正反向边
//        //测试A到其他点的最短距离
//        // System.out.println("A到B的最短距离为：" + test.dijkstra(locationList, "A", "B"));
//        // System.out.println("B到A的最短距离为：" + test.dijkstra(locationList, "B", "A"));
//        // System.out.println("A到C的最短距离为：" + test.dijkstra(locationList, "A", "C"));
//        // System.out.println("C到A的最短距离为：" + test.dijkstra(locationList, "C", "A"));
//        // System.out.println("A到D的最短距离为：" + test.dijkstra(locationList, "A", "D"));
//        // System.out.println("D到A的最短距离为：" + test.dijkstra(locationList, "D", "A"));
//        // System.out.println("A到E的最短距离为：" + test.dijkstra(locationList, "A", "E"));
//        // System.out.println("E到A的最短距离为：" + test.dijkstra(locationList, "E", "A"));
//        // System.out.println("A到F的最短距离为：" + test.dijkstra(locationList, "A", "F"));
//        // System.out.println("F到A的最短距离为：" + test.dijkstra(locationList, "F", "A"));
//        // System.out.println("A到G的最短距离为：" + test.dijkstra(locationList, "A", "G"));
//        // System.out.println("G到A的最短距离为：" + test.dijkstra(locationList, "G", "A"));
//        //测试B到其他点的最短距离
//        System.out.println("B到C的最短距离为：" + test.dijkstra(locationList, "B", "C"));
//        System.out.println("C到B的最短距离为：" + test.dijkstra(locationList, "C", "B"));
//        System.out.println("B到D的最短距离为：" + test.dijkstra(locationList, "B", "D"));
//        System.out.println("D到B的最短距离为：" + test.dijkstra(locationList, "D", "B"));
//        System.out.println("B到E的最短距离为：" + test.dijkstra(locationList, "B", "E"));
//        System.out.println("E到B的最短距离为：" + test.dijkstra(locationList, "E", "B"));
//        System.out.println("B到F的最短距离为：" + test.dijkstra(locationList, "B", "F"));
//        System.out.println("F到B的最短距离为：" + test.dijkstra(locationList, "F", "B"));
//        System.out.println("B到G的最短距离为：" + test.dijkstra(locationList, "B", "G"));
//        System.out.println("G到B的最短距离为：" + test.dijkstra(locationList, "G", "B"));
//    }

//测试调用用户表的数据
public static void main(String[] args) {
    UserDTO userDTO = new UserDTO();
    try {
        System.out.println("尝试查询用户ID: 100001");
        userDTO = ServiceFactory.getUserServiceInstance().getByID(100001);
        if (userDTO == null) {
            System.out.println("未查询到用户信息，请检查数据库中是否存在该用户ID。");
        }
    } catch (Exception e) {
        System.err.println("查询用户信息时发生异常: " + e.getMessage());
        e.printStackTrace();
    }
    // 1.累计碳排放量CCE（Cumulative carbon emissions）
    // 2.积分points
    if (userDTO != null) {
        System.out.println("用户编号：" + userDTO.getUser_id());
        System.out.println("用户姓名：" + userDTO.getUser_name());
        Integer userPoint = userDTO.getUser_point();
        if (userPoint == null) {
            userPoint = 0;
        }
        System.out.println("用户积分：" + userPoint);
    }
}
}