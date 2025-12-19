package GTS.Component;
import javax.swing.JFrame;
import java.awt.*;
import javax.swing.*;

import GTS.zhizhitao.DTO.UserDTO;
import GTS.DatabaseConnection;

import java.sql.Connection;

// 绿色出行系统的主组件
// 登陆后的主界面
// 类似手机app的主界面
// 包括顶部文本标签，底部导航栏，中间内容区域
// 底部导航栏包括按钮：出行，我的，动态
// 顶部文本标签根据底部导航栏的按钮点击事件进行切换
// 中间内容区域根据底部导航栏的按钮点击事件进行切换
public class MainComponent extends JFrame {
    private JLabel topLabel;// 顶部文本标签
    private JPanel bottomPanel;// 底部导航栏
    // 中间内容区域的组件
    private JPanel travelPanel; // 出行面板
    private JPanel dynamicPanel; // 动态面板
    private JPanel personPanel; // 个人信息面板
    private JPanel contentPanel;
    private GTS.zhizhitao.DTO.UserDTO UserDTO;
    private PersonComponent personComponent; // 添加 PersonComponent 成员变量
    private DynamicComponent dynamicComponent; // 添加 DynamicComponent 成员变量

    // 定义常量
    // 底部导航栏的按钮的文本
    private static final String TRAVEL_TEXT = "出行";
    private static final String MY_TEXT = "我的";
    private static final String DYNAMIC_TEXT = "动态";
    // 顶部文本标签的文本
    private static final String TRAVEL_LABEL_TEXT = "出行";
    private static final String MY_LABEL_TEXT = "我的";
    private static final String DYNAMIC_LABEL_TEXT = "动态";

    // 主界面窗口
    public MainComponent(UserDTO UserDTO) {
        this.UserDTO = UserDTO;
        init();
        addComponents();
        addActionListeners();
    }

    // 主组件的初始化函数
    private void init() {
        setTitle("绿色出行系统");
        setSize(405, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());//使用边界布局管理器
    }

    private void addComponents() {
        // 添加顶部文本标签
        topLabel = new JLabel(TRAVEL_LABEL_TEXT);
        topLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(topLabel, BorderLayout.NORTH);

        // 添加底部导航栏
        bottomPanel = createBottomPanel();
        add(bottomPanel, BorderLayout.SOUTH);
        // 初始化组件面板，并传递用户信息 Use 人 DTO 对象

        // personPanel = new PersonComponent(UserDTO).getPanel();
        personComponent = new PersonComponent(UserDTO);//后续需要调用PersonComponent的updateInfo方法
        personPanel = personComponent.getPanel();
        travelPanel = new TravelComponent(UserDTO).getPanel();
        

        //TODO:
        try {
            DatabaseConnection dbConnection = new DatabaseConnection();
            Connection conn = dbConnection.getConnection();
            dynamicComponent = new DynamicComponent(UserDTO, conn);
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        dynamicPanel = dynamicComponent.getPanel();



        contentPanel = new JPanel(new CardLayout());
        contentPanel.add(travelPanel, TRAVEL_TEXT);//这里面板的后面加上字符串，作用是为了方便后面切换面板
        contentPanel.add(personPanel, MY_TEXT);
        contentPanel.add(dynamicPanel, DYNAMIC_TEXT);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 3));
        JButton travelButton = new JButton(TRAVEL_TEXT);
        JButton myButton = new JButton(MY_TEXT);
        JButton dynamicButton = new JButton(DYNAMIC_TEXT);

        travelButton.setBorderPainted(false);
        myButton.setBorderPainted(false);
        dynamicButton.setBorderPainted(false);

        panel.add(travelButton);
        panel.add(myButton);
        panel.add(dynamicButton);
        panel.setBackground(Color.BLACK);
        return panel;
    }

    private void addActionListeners() {
        Component[] components = bottomPanel.getComponents();//获取底部导航栏的组件
        for (Component component : components) {//遍历底部导航栏的组件
            if (component instanceof JButton) {//判断组件是否为按钮
                JButton button = (JButton) component;//将组件转换为按钮
                button.addActionListener(e -> {
                    String command = button.getText();
                    CardLayout cardLayout = (CardLayout) contentPanel.getLayout();//获取中间内容区域的布局管理器
                    switch (command) {
                        case TRAVEL_TEXT:
                            updateUI(TRAVEL_LABEL_TEXT, TRAVEL_TEXT);
                            break;
                        case MY_TEXT:
                            updateUI(MY_LABEL_TEXT, MY_TEXT);
                            break;
                        case DYNAMIC_TEXT:
                            updateUI(DYNAMIC_LABEL_TEXT, DYNAMIC_TEXT);
                            break;
                    }
                });
            }
        }
    }
    //切换界面
    private void updateUI(String labelText, String panelKey) {//panlkey是面板的名称
        topLabel.setText(labelText);
        // 切换中间内容区域的组件
        CardLayout cardLayout = (CardLayout) contentPanel.getLayout();
        cardLayout.show(contentPanel, panelKey);//show方法用于显示指定的组件
        // 当点击个人中心界面时，刷新界面
        if (panelKey.equals(MY_TEXT) && personComponent != null) {
            personComponent.updateInfo();
        }
        //TODO:
        else if (panelKey.equals(DYNAMIC_TEXT) && dynamicComponent != null)
        {
            dynamicComponent.updateInfo();
        }
    }
}


