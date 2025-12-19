package GTS.Component;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

import GTS.zhizhitao.Factory.User.ServiceFactory;
import GTS.zhizhitao.Service.UserService;
import GTS.zhizhitao.DTO.UserDTO;
import GTS.Component.UserComponent;
import GTS.zhizhitao.Service.TravelRecordService;
import GTS.zhizhitao.DTO.TravelRecordDTO;
import GTS.zhizhitao.Factory.TravelRecord.TravelRecordServiceFactory;
import GTS.zhizhitao.Factory.Information.InformationServiceFactory;
import GTS.zhizhitao.Service.InformationService;
import GTS.zhizhitao.DTO.InformationDTO;
import java.util.List;

/**
 * 个人信息组件类
 * 文本标签显示用户名，碳减排总量，积分
 * 按钮显示个人信息，出行记录，排行榜，个人出行记录分析，碳减排排行榜
 * 文本标签功能：
 * 1.获取登录时的用户信息，显示用户名
 * 2.获取碳减排总量，显示碳减排总量
 * 3.获取积分，显示积分
 * 按钮功能：
 * 按钮功能：
 * 1.显示个人信息，跳转个人信息界面
 * 个人信息包括：文本标签：姓名，联系方式，所在地区，用户名。按钮：返回，修改个人信息。
 * 2.显示出行记录，跳转出行记录界面
 * 3.显示排行榜，跳转排行榜界面
 * 4.显示个人出行记录分析，跳转个人出行记录分析界面
 * 5.显示碳减排排行榜，跳转碳减排排行榜界面
 *
 * @author zhangzhitao
 */
public class PersonComponent {
    private UserDTO userDTO; // 存储用户信息的对象

    private JLabel userNameLabel; // 用户名标签
    private JLabel carbonLabel; // 碳减排总量标签
    private JLabel scoreLabel; // 积分标签
    private JButton infoButton; // 个人信息按钮
    private JButton recordButton; // 出行记录按钮
    private JButton rankButton; // 排行榜按钮
    private JButton analysisButton; // 个人出行记录分析按钮
    private JButton Env_infoButton; //环保资讯按钮

    private JButton modifyButton; // 修改个人信息按钮
    private JButton confirmModifyButton;// 确认修改信息按钮
    // 修改面板的文本标签和文本框
    private JLabel nameModifyLabel; // 姓名标签
    private JTextField nameModifyTextField; // 姓名文本框
    private JLabel userTelModifyLabel; // 联系方式标签
    private JTextField userTelModifyTextField; // 联系方式文本框
    private JLabel userRegionModifyLabel; // 所在地区标签
    private JTextField userRegionModifyTextField; // 所在地区文本框
    private JLabel userNameModifyLabel; // 用户名标签
    private JTextField userNameModifyTextField; // 用户名文本框
    private JLabel totalLabel;// 碳减排总量标签


    // 面板
    private JPanel personPanel;
    private JPanel PersonInfoPanel;
    private JPanel labelPanel;
    private JPanel buttonPanel;
    private JPanel modifyPanel;
    private JPanel recordPanel;
    private JPanel rankPanel;  // 排行榜面板
    private JPanel analysisPanel;  // 个人出行记录分析面板
    private JPanel InfoPanel;  // 资讯面板
    //TODO：表格
    private JTable rankTable;
    private JTable analysisTable;  // 分析表格
    //TODO：滚动面板
    private JScrollPane rankScrollPane;
    private JScrollPane analysisScrollPane;  // 表格滚动条

    // 返回按钮
    private JButton backButton;
    private JButton PersonInfobackButton; // 个人信息界面返回按钮
    private JButton modifybackButton; // 修改个人信息界面返回按钮
    private JButton recordbackButton; // 出行记录界面返回按钮
    private JButton analysisBackButton;  // 分析界面返回按钮
    private JButton InfobackButtom;  // 资讯界面返回按钮

    public PersonComponent(UserDTO userDTO) {
        this.userDTO = userDTO;
        init();
        addComponents();
        addActionListeners();

    }

    private void init() {
        personPanel = new JPanel(new BorderLayout());
        personPanel.setBackground(Color.WHITE);
    }

    private void addComponents() {
        // 创建标签面板
        this.labelPanel = createLabelPanel();
        // 创建按钮面板
        this.buttonPanel = createButtonPanel();
        // 创建个人信息展示界面
        this.PersonInfoPanel = ShowPersonInformationPanel();
        // 创建修改面板
        this.modifyPanel = modifyPanel();
        // 创建出行记录面板
        this.recordPanel = recordPanel();
        //创建资讯面板
        this.InfoPanel = InfoPanel();
        // 将标签面板和按钮面板添加到主面板中
        personPanel.add(labelPanel, BorderLayout.NORTH);
        personPanel.add(buttonPanel, BorderLayout.CENTER);
        // 优先显示标签面板和按钮面板

        //TODO：创建排行榜面板
        initRankPanel();
        //TODO： 创建个人出行记录分析面板
        initAnalysisPanel();
    }

    private JPanel createLabelPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        userNameLabel = new JLabel("用户名: ");
        carbonLabel = new JLabel("碳减排总量: ");
        scoreLabel = new JLabel("积分: ");

        // 用户名文本标签后面添加文本标签，显示用户名
        // 获取用户名，显示用户名
        Integer userPointObj = userDTO.getUser_point(); // 获取用户积分
        int userPoint;
        if (userPointObj != null) {
            userPoint = userPointObj.intValue();
            // 使用 pointValue 进行后续操作
        } else {
            // 处理 user_point 为 null 的情况，例如设置默认值
            userPoint = 0;
        }
        Double userCCEObj = userDTO.getUser_CCE(); // 获取用户碳排放量对象
        double userCCE;
        if (userCCEObj != null) {
            userCCE = userCCEObj.doubleValue();
        } else {
            // 处理 user_CCE 为 null 的情况，例如设置默认值为 0
            userCCE = 0;
        }
        userNameLabel.setText("用户名: " + userDTO.getUser_name());
        carbonLabel.setText("碳减排总量: " +userDTO.getUser_CCE()+"kg");
        scoreLabel.setText("积分: " + userDTO.getUser_point());
        System.out.println(userDTO.getUser_name());
        System.out.println(userDTO.getUser_CCE());
        System.out.println(userDTO.getUser_point());
        panel.add(userNameLabel);
        panel.add(carbonLabel);
        panel.add(scoreLabel);
        return panel;
    }


    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        infoButton = new JButton("个人信息                                                                                                     ");
        recordButton = new JButton("出行记录                                                                                                     ");
        rankButton = new JButton("排行榜                                                                                                         ");
        analysisButton = new JButton("个人出行记录分析                                                                                     ");
        Env_infoButton = new JButton("环保资讯                                                                                                     ");

        panel.add(infoButton);
        panel.add(recordButton);
        panel.add(rankButton);
        panel.add(analysisButton);
        panel.add(Env_infoButton);
        return panel;
    }

    // 创建个人信息展示面板
    private JPanel ShowPersonInformationPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        // 显示姓名
        JLabel nameLabel = new JLabel("姓名: " + userDTO.getName());
        panel.add(nameLabel);

        // 显示联系方式
        JLabel userTelLabel = new JLabel("联系方式: " + userDTO.getUser_tel());
        panel.add(userTelLabel);

        // 显示所在地区
        JLabel userRegionLabel = new JLabel("所在地区: " + userDTO.getUser_region());
        panel.add(userRegionLabel);

        // 显示用户名
        JLabel userNameLabel = new JLabel("用户名: " + userDTO.getUser_name());
        panel.add(userNameLabel);
        // 修改按钮
        this.modifyButton = new JButton("修改个人信息");
        panel.add(modifyButton);

        // 返回按钮
        this.PersonInfobackButton = new JButton("返回");
        panel.add(PersonInfobackButton);

        return panel;

    }

    // 修改面板
    private JPanel modifyPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // 设置布局为垂直排列

        // 修改面板的文本标签和文本框
        this.nameModifyLabel = new JLabel("姓名: ");
        this.nameModifyTextField = new JTextField();
        this.userTelModifyLabel = new JLabel("联系方式: ");
        this.userTelModifyTextField = new JTextField();
        this.userRegionModifyLabel = new JLabel("所在地区: ");
        this.userRegionModifyTextField = new JTextField();
        this.userNameModifyLabel = new JLabel("用户名: ");
        this.userNameModifyTextField = new JTextField();

        // 将标签和文本框添加到面板
        panel.add(nameModifyLabel);
        panel.add(nameModifyTextField);
        panel.add(userTelModifyLabel);
        panel.add(userTelModifyTextField);
        panel.add(userRegionModifyLabel);
        panel.add(userRegionModifyTextField);
        panel.add(userNameModifyLabel);
        panel.add(userNameModifyTextField);

        // 返回按钮
        this.modifybackButton = new JButton("返回");
        panel.add(modifybackButton);

        // 确认修改按钮
        this.confirmModifyButton = new JButton("确认修改");
        panel.add(confirmModifyButton);

        return panel;

    }

    private JTextArea recordTextArea; // 新增一个成员变量，用于存储记录文本区域

    // 出行记录面板
    private JPanel recordPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // 滚动面板和文本区域
        recordTextArea = new JTextArea();
        recordTextArea.setEditable(false); // 设置为只读
        recordTextArea.setLineWrap(true); // 设置自动换行
        JScrollPane scrollPane = new JScrollPane(recordTextArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        // 标签面板
        JPanel labelPanel = new JPanel();
        // 修改布局为横向排列
        labelPanel.setLayout(new BoxLayout(labelPanel, BoxLayout.X_AXIS));
        JLabel recordTimeLabel = new JLabel("记录时间  ");
        labelPanel.add(recordTimeLabel);
        JLabel startLabel = new JLabel("起点  ");
        labelPanel.add(startLabel);
        JLabel endLabel = new JLabel("终点  ");
        labelPanel.add(endLabel);
        JLabel distanceLabel = new JLabel("距离  ");
        labelPanel.add(distanceLabel);
        JLabel travelModeLabel = new JLabel("出行方式  ");
        labelPanel.add(travelModeLabel);
        JLabel carbonLabel = new JLabel("碳减排量  ");
        labelPanel.add(carbonLabel);
        panel.add(labelPanel, BorderLayout.NORTH);

        // 返回按钮
        this.recordbackButton = new JButton("返回");
        panel.add(recordbackButton, BorderLayout.SOUTH);

        return panel;
    }

    // 新增一个方法，用于加载出行记录
    private void loadTravelRecords() {
        try {
            List<TravelRecordDTO> records = TravelRecordServiceFactory.getTravelRecordServiceInstance()
                    .findByUserId(userDTO.getUser_id());
            StringBuilder sb = new StringBuilder();// 用于存储记录文本区域的文本
            for (TravelRecordDTO record : records) {
                sb.append("记录时间:").append(record.getTravel_time()).append("\n");
                sb.append("起点:").append(record.getTravel_start()).append("  ");
                sb.append("终点:").append(record.getTravel_end()).append("  ");
                sb.append("距离:").append(record.getTravel_distance()).append("  ");
                sb.append("出行方式:").append(record.getTravel_type()).append("  ");
                sb.append("碳减排量:").append(record.getTravel_emission()).append("\n");
                sb.append("--------------------------------------------------------------------------------------\n");
            }
            recordTextArea.setText(sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "获取出行记录失败", "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    //TODO：创建排行榜面板
    private void initRankPanel() {
        rankPanel = new JPanel(new BorderLayout());
        rankPanel.setBackground(Color.WHITE);

        // 创建表格模型
        String[] columnNames = {"排名", "用户名", "碳减排量(kg)"};
        Object[][] data = getRankData();  // 获取排行榜数据

        // 创建表格
        rankTable = new JTable(data, columnNames);
        rankTable.setEnabled(false);  // 禁止编辑
        rankScrollPane = new JScrollPane(rankTable);

        // 返回按钮
        JButton rankBackButton = new JButton("返回");

        // 添加组件
        rankPanel.add(new JLabel("碳减排排行榜", JLabel.CENTER), BorderLayout.NORTH);
        rankPanel.add(rankScrollPane, BorderLayout.CENTER);
        rankPanel.add(rankBackButton, BorderLayout.SOUTH);

        // 返回按钮事件
        rankBackButton.addActionListener(e -> {
            personPanel.remove(rankPanel);
            personPanel.add(labelPanel, BorderLayout.NORTH);
            personPanel.add(buttonPanel, BorderLayout.CENTER);
            personPanel.revalidate();
            personPanel.repaint();
        });
    }
    //TODO： 创建个人出行记录分析面板
    private void initAnalysisPanel() {
        analysisPanel = new JPanel(null);
        analysisPanel.setBackground(Color.WHITE);
        analysisPanel.setPreferredSize(new Dimension(405, 720));

        // 标题标签
        JLabel titleLabel = new JLabel("个人出行记录分析", JLabel.CENTER);
        titleLabel.setBounds(0, 10, 405, 30);
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 18));
        analysisPanel.add(titleLabel);

        // 表格滚动面板
        analysisTable = new JTable(getAnalysisData(), new String[]{"出行方式", "使用次数", "总距离(km)", "平均距离(km)", "碳减排量(kg)"});
        analysisTable.setEnabled(false);
        analysisScrollPane = new JScrollPane(analysisTable);
        analysisScrollPane.setBounds(10, 50, 385, 450); // 表格区域
        analysisPanel.add(analysisScrollPane);

        // 计算并显示最常用出行方式
        String mostUsedType = getMostUsedTravelType();
        JLabel mostUsedLabel = new JLabel("最常用的出行方式: " + mostUsedType, JLabel.CENTER);
        mostUsedLabel.setBounds(10, 510, 385, 30);
        mostUsedLabel.setFont(new Font("微软雅黑", Font.BOLD, 14));
        analysisPanel.add(mostUsedLabel);

        // 计算总碳减排量
        double totalEmission = calculateTotalEmission();
        totalLabel = new JLabel("总碳减排量: " + String.format("%.2f", totalEmission) + "kg", JLabel.CENTER);
        totalLabel.setBounds(10, 540, 385, 30);
        totalLabel.setFont(new Font("微软雅黑", Font.BOLD, 14));
        analysisPanel.add(totalLabel);

        // 返回按钮
        analysisBackButton = new JButton("返回");
        analysisBackButton.setBounds(150, 600, 105, 40); // 居中按钮
        analysisPanel.add(analysisBackButton);

        analysisBackButton.addActionListener(e -> {
            personPanel.remove(analysisPanel);
            personPanel.add(labelPanel, BorderLayout.NORTH);
            personPanel.add(buttonPanel, BorderLayout.CENTER);
            personPanel.revalidate();
            personPanel.repaint();
        });
    }

    //TODO：从数据库中按照碳减排量排序获取排行榜数据
    //TODO：排行榜代码
    private Object[][] getRankData() {
        try {
            UserService userService = null;
            userService = ServiceFactory.getUserServiceInstance();//获取用户服务对象
            List<UserDTO> users = userService.findByuser_CCE();//获取所有用户信息,并按照碳减排量排序

            Object[][] data = new Object[users.size()][3];
            for (int i = 0; i < users.size(); i++) {
                UserDTO user = users.get(i);
                data[i][0] = i + 1; // 排名
                data[i][1] = user.getUser_name(); // 用户名
                data[i][2] = String.format("%.2f", user.getUser_CCE()); // 碳减排量(保留两位小数)
            }

            return data;
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return new Object[0][0];
        }

    }

    //TODO：从数据库中按照出行方式分组获取个人出行记录分析数据
    //TODO：分析代码
    private Object[][] getAnalysisData() {
        try {
            TravelRecordService service = TravelRecordServiceFactory.getTravelRecordServiceInstance();
            List<TravelRecordDTO> records = service.findByUserId(userDTO.getUser_id());
            // 定义出行类型数组
            String[] travelTypes = {"Shared", "Bus", "Subway"};
            int[] counts = new int[travelTypes.length];
            double[] distances = new double[travelTypes.length];
            double[] emissions = new double[travelTypes.length];
            // 统计每种出行类型的数据
            for (TravelRecordDTO record : records) {
                for (int i = 0; i < travelTypes.length; i++) {
                    if (travelTypes[i].equals(record.getTravel_type())) {
                        counts[i]++;
                        distances[i] += record.getTravel_distance();
                        emissions[i] += record.getTravel_emission();
                        break;
                    }
                }
            }
            // 计算有效数据行数（排除计数为0的类型）
            int validRows = 0;
            for (int count : counts) {
                if (count > 0) {
                    validRows++;
                }
            }
            // 转换为表格数据，出行方式、使用次数、总距离、平均距离、碳减排量
            Object[][] result = new Object[validRows][5];
            int rowIndex = 0;
            for (int i = 0; i < travelTypes.length; i++) {
                if (counts[i] > 0) {
                    result[rowIndex][0] = travelTypes[i];  // 出行方式
                    result[rowIndex][1] = counts[i];      // 使用次数
                    result[rowIndex][2] = String.format("%.2f", distances[i]);  // 总距离
                    // 计算平均出行距离 = 总距离/使用次数
                    result[rowIndex][3] = String.format("%.2f", distances[i]/counts[i]);  // 平均距离
                    result[rowIndex][4] = String.format("%.2f", emissions[i]);  // 碳减排量
                    rowIndex++;
                }
            }

            return result;
        } catch (Exception e) {
            e.printStackTrace();
            return new Object[][] {
                    {"数据加载失败", "-", "-", "-", "-"}
            };
        }
    }

    //TODO：计算用户的碳减排总量
    private double calculateTotalEmission() {
        try {
            TravelRecordService service = TravelRecordServiceFactory.getTravelRecordServiceInstance();
            List<TravelRecordDTO> records = service.findByUserId(userDTO.getUser_id());

            double total = 0;
            for (TravelRecordDTO record : records) {
                total += record.getTravel_emission();
            }
            return total;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    //TODO： 计算用户的最常用出行方式
    private String getMostUsedTravelType() {
        try {
            TravelRecordService service = TravelRecordServiceFactory.getTravelRecordServiceInstance();
            List<TravelRecordDTO> records = service.findByUserId(userDTO.getUser_id());
            if (records.isEmpty()) {
                return "无出行记录";
            }
            String[] travelTypes = {"Shared", "Bus", "Subway"};
            int[] typeCounts = new int[travelTypes.length];
            // 统计每种出行方式的使用次数
            for (TravelRecordDTO record : records) {
                for (int i = 0; i < travelTypes.length; i++) {
                    if (travelTypes[i].equals(record.getTravel_type())) {
                        typeCounts[i]++;
                        break;
                    }
                }
            }
            int maxIndex = 0;
            for (int i = 1; i < typeCounts.length; i++) {
                if (typeCounts[i] > typeCounts[maxIndex]) {
                    maxIndex = i;
                }
            }

            if (typeCounts[maxIndex] == 0) {
                return "无出行记录";
            }
            return travelTypes[maxIndex];
        } catch (Exception e) {
            e.printStackTrace();
            return "计算失败";
        }
    }

    public void updateInfo() {
        Integer userPointObj = userDTO.getUser_point(); // 获取用户积分
        int userPoint;
        if (userPointObj != null) {
            userPoint = userPointObj.intValue();
        } else {
            userPoint = 0;
        }
        scoreLabel.setText("积分: " + userPoint);
        carbonLabel.setText("碳减排总量: " +userDTO.getUser_CCE()+"kg");
    }


    //监听器
    private void addActionListeners() {
        // 添加个人信息按钮的事件监听器，当点击按钮时，跳转个人信息界面
        infoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                // 移除按钮面板和标签面板
                personPanel.remove(buttonPanel);
                personPanel.remove(labelPanel);
                // 添加个人信息展示面板
                personPanel.add(PersonInfoPanel, BorderLayout.NORTH);
                // 重新验证并绘制面板
                personPanel.revalidate();
                personPanel.repaint();
            }
        });
        // 个人信息界面返回按钮
        PersonInfobackButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                // 移除个人信息展示面板
                personPanel.remove(PersonInfoPanel);
                // 添加按钮面板和标签面板
                personPanel.add(labelPanel, BorderLayout.NORTH);
                personPanel.add(buttonPanel, BorderLayout.CENTER);
                // 重新验证并绘制面板
                personPanel.revalidate();
                personPanel.repaint();
            }
        });
        // 个人信息修改界面
        modifyButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                // 创建修改个人信息组件对象，传入用户信息对象，跳转到修改个人信息界面
                personPanel.remove(PersonInfoPanel);
                personPanel.add(modifyPanel, BorderLayout.NORTH);
                // 重新验证并绘制面板
                personPanel.revalidate();
                personPanel.repaint();

            }
        });
        // 修改个人信息界面返回按钮
        modifybackButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                // 移除修改个人信息面板
                personPanel.remove(modifyPanel);
                // 添加个人信息展示面板
                personPanel.add(PersonInfoPanel, BorderLayout.NORTH);
                // 重新验证并绘制面板
                personPanel.revalidate();
                personPanel.repaint();
            }
        });
        // 修改个人信息界面确认修改按钮
        confirmModifyButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                // 获取修改后的信息，更新用户信息对象，更新数据库，更新个人信息展示面板
                String name = nameModifyTextField.getText();
                String userTel = userTelModifyTextField.getText();
                String userRegion = userRegionModifyTextField.getText();
                String userName = userNameModifyTextField.getText();
                // 更新用户信息对象
                userDTO.setName(name);
                userDTO.setUser_tel(userTel);
                userDTO.setUser_region(userRegion);
                userDTO.setUser_name(userName);

                UserService userService = null;
                try {
                    userService = ServiceFactory.getUserServiceInstance();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "获取用户服务实例失败", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    userService.Update(userDTO);
                    // 更新个人信息展示面板的信息
                    updatePersonInfoPanel();
                    // 更新个人中心面板的用户信息
                    userNameLabel.setText("用户名: " + userDTO.getUser_name());
                    // 提示修改成功
                    JOptionPane.showMessageDialog(null, "修改成功", "提示", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "更新用户信息失败", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        // 出行记录按钮
        recordButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                // 移除按钮面板和标签面板
                personPanel.remove(buttonPanel);
                personPanel.remove(labelPanel);
                // 重新加载出行记录
                loadTravelRecords();
                // 添加出行记录面板
                personPanel.add(recordPanel);
                // 重新验证并绘制面板
                personPanel.revalidate();
                personPanel.repaint();
            }
        });
        // 出行记录界面返回按钮
        recordbackButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                // 移除出行记录面板
                personPanel.remove(recordPanel);
                // 添加按钮面板和标签面板
                personPanel.add(labelPanel, BorderLayout.NORTH);
                personPanel.add(buttonPanel, BorderLayout.CENTER);
                // 重新验证并绘制面板
                personPanel.revalidate();
                personPanel.repaint();
            }
        });

        //TODO：排行榜按钮
        rankButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                //移除按钮面板和标签面板
                personPanel.remove(buttonPanel);
                personPanel.remove(labelPanel);
                personPanel.remove(rankPanel);
                // 重新加载出行记录
                initRankPanel();
                personPanel.add(rankPanel, BorderLayout.NORTH);


                // 重新验证并绘制面板
                personPanel.revalidate();
                personPanel.repaint();

            }
        });

        //TODO： 分析按钮
        analysisButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                //移除按钮面板和标签面板
                personPanel.remove(buttonPanel);
                personPanel.remove(labelPanel);
                personPanel.remove(analysisPanel);
                initAnalysisPanel();
                personPanel.add(analysisPanel, BorderLayout.NORTH);


                // 重新验证并绘制面板
                personPanel.revalidate();
                personPanel.repaint();

            }
        });

        // 在addActionListeners()方法中的资讯按钮事件
        Env_infoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                personPanel.remove(buttonPanel);
                personPanel.remove(labelPanel);
                personPanel.add(InfoPanel);
                personPanel.revalidate();
                personPanel.repaint();
            }
        });

        // 资讯返回按钮事件
        InfobackButtom.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                personPanel.remove(InfoPanel);
                personPanel.add(labelPanel, BorderLayout.NORTH);
                personPanel.add(buttonPanel, BorderLayout.CENTER);
                personPanel.revalidate();
                personPanel.repaint();
            }
        });


    }

    // 添加一个方法用于更新个人信息展示面板
    private void updatePersonInfoPanel() {
        // 找到个人信息展示面板中的所有标签并更新
        Component[] components = PersonInfoPanel.getComponents();
        for (Component component : components) {
            if (component instanceof JLabel) {
                JLabel label = (JLabel) component;
                String text = label.getText();
                if (text.startsWith("姓名: ")) {
                    label.setText("姓名: " + userDTO.getName());
                } else if (text.startsWith("联系方式: ")) {
                    label.setText("联系方式: " + userDTO.getUser_tel());
                } else if (text.startsWith("所在地区: ")) {
                    label.setText("所在地区: " + userDTO.getUser_region());
                } else if (text.startsWith("用户名: ")) {
                    label.setText("用户名: " + userDTO.getUser_name());
                }
            }
        }
    }


    public JPanel getPanel() {
        return personPanel;
    }

    // 资讯面板方法
    private JPanel InfoPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea infoTextArea = new JTextArea();
        infoTextArea.setEditable(false);
        infoTextArea.setLineWrap(true);
        JScrollPane scrollPane = new JScrollPane(infoTextArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        this.InfobackButtom = new JButton("返回");
        panel.add(InfobackButtom, BorderLayout.SOUTH);

        // 加载资讯信息
        try {
            InformationService informationService = InformationServiceFactory.getInformationServiceInstance();
            List<InformationDTO> informationList = informationService.getAll();
            StringBuilder sb = new StringBuilder();
            for (InformationDTO info : informationList) {
                sb.append("类型: ").append(info.getInfo_type()).append("\n");
                sb.append("内容: ").append(info.getInfo_text()).append("\n");
                sb.append("------------------------\n");
            }
            infoTextArea.setText(sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "获取资讯信息失败", "错误", JOptionPane.ERROR_MESSAGE);
        }

        return panel;
    }



}
