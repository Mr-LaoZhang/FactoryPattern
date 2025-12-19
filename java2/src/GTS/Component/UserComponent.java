package GTS.Component;

import GTS.zhizhitao.Factory.User.ServiceFactory;
import GTS.zhizhitao.DTO.UserDTO;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Timer;
import java.util.TimerTask; 

// 创建一个用户组件类
public class UserComponent extends JFrame {
    // 定义一个UserDTO对象，用于存储用户信息，并且可以在不同的组件之间共享
    private GTS.zhizhitao.DTO.UserDTO userDTO;
    // 登录界面组件
    private JTextField userIDTextField;
    private JTextField passwordField;
    private JButton loginButton;
    private JButton registerButton1;// 注册1按钮，用于跳转到注册界面
    // 注册界面组件
    private JTextField nameTextField;
    private JTextField user_telTextField;
    private JTextField user_regionTextField;
    private JTextField user_nameTextField;
    private JTextField user_passwordTextField;
    private JButton registerButton2;// 注册2按钮，用于注册用户信息
    private JButton cancelButton;
    // 面板
    private JPanel loginPanel;
    private JPanel registerPanel;
    private JPanel contentPanel; // 中心面板，用于显示不同的面板

    private int currentAttempts = 0;
    //倒计时
    private JLabel countdownLabel;
    private int limitSec;// 倒计时时间
    private int curSec;// 当前时间


    public UserComponent() {
        init();
        loginPanel = LoginPanel();
        registerPanel = RegisterPanel();

        addListeners();

        contentPanel = new JPanel(new CardLayout());
        contentPanel.add(loginPanel, "login");

        add(contentPanel);
    }

    private void init() {
        this.setTitle("用户登录界面");
        this.setBounds(400, 50, 630, 450);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
    }

    // 登录界面组件
    private JPanel LoginPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel titleLabel = new JLabel("用户登录界面");
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 22));
        titleLabel.setBounds(220, 20, 180, 51);
        panel.add(titleLabel);

        JLabel userIDLabel = new JLabel("用户账号:");
        userIDLabel.setBounds(190, 80, 75, 25);
        panel.add(userIDLabel);

        userIDTextField = new JTextField();
        userIDTextField.setBounds(250, 80, 164, 30);
        panel.add(userIDTextField);

        JLabel passwordLabel = new JLabel("用户密码:");
        passwordLabel.setBounds(190, 130, 75, 25);
        panel.add(passwordLabel);

        passwordField = new JTextField();
        passwordField.setBounds(250, 130, 164, 30);
        panel.add(passwordField);

        loginButton = new JButton("登录");
        loginButton.setBounds(220, 180, 164, 30);
        panel.add(loginButton);

        registerButton1 = new JButton("注册");
        registerButton1.setBounds(220, 225, 164, 30);
        panel.add(registerButton1);

        // 添加倒计时标签
        countdownLabel = new JLabel("");
        countdownLabel.setBounds(420, 130, 164, 30);
        panel.add(countdownLabel);

        return panel;
    }

    // 注册界面组件
    private JPanel RegisterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel titleLabel = new JLabel("用户注册界面");
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 22));
        titleLabel.setBounds(220, 20, 180, 51);
        panel.add(titleLabel);

        JLabel nameLabel = new JLabel("姓名:");
        nameLabel.setBounds(190, 80, 75, 25);
        panel.add(nameLabel);

        nameTextField = new JTextField();
        nameTextField.setBounds(230, 80, 164, 30);
        panel.add(nameTextField);

        JLabel userTelLabel = new JLabel("联系方式:");
        userTelLabel.setBounds(175, 130, 75, 25);
        panel.add(userTelLabel);

        user_telTextField = new JTextField();
        user_telTextField.setBounds(230, 130, 164, 30);
        panel.add(user_telTextField);

        JLabel userRegionLabel = new JLabel("所在地区:");
        userRegionLabel.setBounds(175, 180, 75, 25);
        panel.add(userRegionLabel);

        user_regionTextField = new JTextField();
        user_regionTextField.setBounds(230, 180, 164, 30);
        panel.add(user_regionTextField);

        JLabel userNameLabel = new JLabel("用户名:");
        userNameLabel.setBounds(185, 230, 75, 25);
        panel.add(userNameLabel);

        user_nameTextField = new JTextField();
        user_nameTextField.setBounds(230, 230, 164, 30);
        panel.add(user_nameTextField);

        JLabel userPasswordLabel = new JLabel("密码:");
        userPasswordLabel.setBounds(190, 280, 75, 25);
        panel.add(userPasswordLabel);

        user_passwordTextField = new JTextField();
        user_passwordTextField.setBounds(230, 280, 164, 30);
        panel.add(user_passwordTextField);

        registerButton2 = new JButton("注册");
        registerButton2.setBounds(220, 330, 164, 30);
        panel.add(registerButton2);

        cancelButton = new JButton("取消");
        cancelButton.setBounds(220, 375, 164, 30);
        panel.add(cancelButton);

        return panel;
    }

    public UserDTO getUserDTO() {
        return userDTO;
    }

    private void addListeners() {
        /**
         * 面板的移除和添加相当于重新加载界面，而面板的可视化true和false相当于显示和隐藏界面。
         * 当数据库更新时，需要重新加载界面，而不是直接显示和隐藏界面。所以用可视化的方法不能实现实时更新
         */
        // 添加登录按钮事件监听器
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                handleLogin();
            }
        });

        // 添加注册按钮1事件监听器
        registerButton1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                // 移除登录界面，显示注册界面
                contentPanel.remove(loginPanel);
                contentPanel.add(registerPanel, "register");
                contentPanel.revalidate();
                contentPanel.repaint();
            }
        });

        // 添加注册按钮2事件监听器
        registerButton2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                handleRegistration();
            }
        });

        // 添加注册取消按钮事件监听器
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evt) {
                // 移除注册界面，显示登录界面
                contentPanel.remove(registerPanel);
                contentPanel.add(loginPanel, "login");
                contentPanel.revalidate();
                contentPanel.repaint();
            }
        });
    }

    /**
     * 处理登录逻辑
     */
    private void handleLogin() {
        String userIDStr = userIDTextField.getText();
        String password = passwordField.getText();

        try {
            int userID = Integer.parseInt(userIDStr);
            // 调用ServiceFactory中的getUserServiceInstance方法获取UserService实例，然后调用getByID方法获取用户信息
            UserDTO user_id = ServiceFactory.getUserServiceInstance().getByID(userID);// UserDTO可以改为泛用类var
            if (user_id != null) {
                if (user_id.getUser_password().equals(password)) {
                    // 校验成功，创建MainComponent对象并显示，将用户编号传递给MainComponent对象
                    MainComponent mainComponent = new MainComponent(user_id);
                    mainComponent.setVisible(true);
                    dispose();
                } else { currentAttempts++;
                    JOptionPane.showMessageDialog(null, "密码错误，你还剩" + (3 - currentAttempts) + "次机会");
                    //增加重试限制时间显示
                    if(currentAttempts>=3){
                        checkPasswordAttempts(currentAttempts);
                        currentAttempts = 0;
                    }
                    System.out.println("密码错误次数：" + currentAttempts);
                }
            } else {
                JOptionPane.showMessageDialog(null, "用户不存在");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "请输入有效的用户账号");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "登录过程中出现错误，请稍后重试");
        }
    }

    /**
     * 处理注册逻辑
     */
    private void handleRegistration() {
        try {
            // 创建一个新的UserDTO对象，用于存储注册信息
            UserDTO newUser = new GTS.zhizhitao.DTO.UserDTO();
            if (!validateRegistration()) {
                return; // 如果注册信息不完整，则不执行注册操作
            }
            newUser.setName(nameTextField.getText());
            newUser.setUser_tel(user_telTextField.getText());
            newUser.setUser_region(user_regionTextField.getText());
            newUser.setUser_name(user_nameTextField.getText());
            newUser.setUser_password(user_passwordTextField.getText());
            ServiceFactory.getUserServiceInstance().add(newUser);
            // 调用ServiceFactory中的getUserServiceInstance方法获取UserService实例，然后调用getByName方法获取用户信息
            newUser.setUser_id(ServiceFactory.getUserServiceInstance().getByName(newUser.getUser_name()).getUser_id());
            // 将刚刚注册的用户信息显示在登录界面的用户账号输入框中
            userIDTextField.setText(String.valueOf(newUser.getUser_id()));
            // 注册成功后清除注册界面的输入框内容
            nameTextField.setText("");
            user_telTextField.setText("");
            user_regionTextField.setText("");
            user_nameTextField.setText("");
            user_passwordTextField.setText("");
            JOptionPane.showMessageDialog(null, "注册成功");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "注册过程中出现错误，请稍后重试");
        }
    }

    // 注册校验，如果姓名、联系方式、所在地区、用户名、密码为空，则弹出提示框，提示用户输入完整信息。
    private boolean validateRegistration() {
        if (nameTextField.getText().isEmpty() || user_telTextField.getText().isEmpty()
                || user_regionTextField.getText().isEmpty() || user_nameTextField.getText().isEmpty()
                || user_passwordTextField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "请输入完整信息");
            return false;
        }
        return true;
    }

    // 添加密码次数限制方法
    private void checkPasswordAttempts(int currentAttempts) {
        int maxAttempts = 3;
        if (currentAttempts >= maxAttempts) {
            initialize(5);
            // 假设在类中添加一个成员变量来引用倒计时标签
            // 这里简单处理，可根据实际情况优化
            JLabel countdownLabel = getCountdownLabelFromLoginPanel(); 
            countdownLabel.setText("请" + limitSec + "秒后重试");
            //停止用户交互 
            loginButton.setEnabled(false);
            
            javax.swing.Timer timer = new javax.swing.Timer(1000, e -> {//Timer是一个定时器类，用于定时执行任务。
                //TimerTask是一个抽象类，用于定义定时任务。
                if (curSec > 0) {
                    curSec--;
                    countdownLabel.setText("请" + curSec + "秒后重试");
                    if (curSec == 0) {
                        loginButton.setEnabled(true); // 恢复用户交互
                    }
                } else {
                    ((javax.swing.Timer) e.getSource()).stop();//停止定时器
                    countdownLabel.setText("");
                }
            });
            timer.start();
            //启动定时器放在这里，而不是在startCountdown方法中。这样可以确保定时器在倒计时开始时就已经启动，而不是在倒计时结束后才启动。
        }
    }

    // 倒计时初始化
    public void initialize(int limitSec) {
        this.limitSec = limitSec;
        this.curSec = limitSec;
    }

    // 用于获取登录界面的倒计时标签
private JLabel getCountdownLabelFromLoginPanel() {
    Component[] components = loginPanel.getComponents();
    for (Component component : components) {
        if (component instanceof JLabel) {
            JLabel label = (JLabel) component;
            if (label.getText().isEmpty()) {
                return label;
            }
        }
    }
    return null;
}


}
