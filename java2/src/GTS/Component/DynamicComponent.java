package GTS.Component;

import GTS.zhizhitao.DTO.UserDTO;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import javax.swing.border.EmptyBorder;

public class DynamicComponent {
    private UserDTO userDTO;
    private Connection connection; // 数据库连接

    // 界面组件
    private JLabel userNameLabel;
    private JLabel carbonLabel;
    // 按钮
    private JButton myDynamicButton;
    private JButton myFriendButton;
    private JButton postButton;
    private JButton myDynamicbackButton;
    private JButton myFriendbackButton;
    private JButton postbackButton;
    // 面板
    private JPanel dynamicPanel;
    private JPanel labelPanel;
    private JPanel buttonPanel;
    private JPanel myDynamicPanel;
    private JPanel myFriendPanel;
    private JPanel postPanel;
    private JTextArea postTextArea;
    private JList<String> friendList;
    private JList<String> dynamicList;
    private JTextArea commentTextArea;
    private JButton commentButton;
    private JDialog commentDialog; // 评论弹窗
    private JTextArea commentInputArea; // 评论输入框
    private JButton submitCommentButton; // 提交评论按钮
    private JPanel commentsPanel; // 显示评论的面板
    private int currentSelectedTweetId; // 当前选中的推文ID


    public DynamicComponent(UserDTO userDT,Connection connection) {
        this.userDTO = userDT;
        if (connection == null) {
            throw new IllegalArgumentException("数据库连接不能为null");
        }
        this.connection = connection;
        init();
        addComponents();
        addActionListeners();
    }

    private void init() {
        dynamicPanel = new JPanel(new BorderLayout());
        dynamicPanel.setBackground(Color.WHITE);
    }

    private void addComponents() {
        this.labelPanel = createLabelPanel();
        this.buttonPanel = createButtonPanel();
        this.myDynamicPanel = createMyDynamicPanel();
        this.myFriendPanel = createMyFriendPanel();
        this.postPanel = createPostPanel();

        dynamicPanel.add(labelPanel, BorderLayout.NORTH);
        dynamicPanel.add(buttonPanel, BorderLayout.CENTER);
    }

    private JPanel createLabelPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        userNameLabel = new JLabel("用户名: " + userDTO.getUser_name());
        carbonLabel = new JLabel("碳减排总量: " + formatCarbonValue(userDTO.getUser_CCE()) + "kg");
        panel.add(userNameLabel);
        panel.add(carbonLabel);
        return panel;
    }

    private String formatCarbonValue(Double value) {
        return value != null ? String.format("%.1f", value) : "0.0";
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        myDynamicButton = new JButton("我的动态和好友动态");
        myFriendButton = new JButton("我的好友");
        postButton = new JButton("发布动态");
        panel.add(myDynamicButton);
        panel.add(myFriendButton);
        panel.add(postButton);
        return panel;
    }
    //TODO：创建我的动态和好友动态面板
    private JPanel createMyDynamicPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // 获取动态数据
        DefaultListModel<String> listModel = new DefaultListModel<>();
        List<Integer> tweetIds = new ArrayList<>();
        try {
            String query = "SELECT t.tweet_id,t.tweet_content, t.tweet_time, t.tweet_likes, u.user_name " +
                    "FROM tweet t JOIN user u ON t.user_id = u.user_id " +
                    "WHERE t.user_id = ? OR t.user_id IN " +
                    "(SELECT friend_id FROM friend WHERE user_id = ?) " +
                    "ORDER BY t.tweet_time DESC";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setInt(1, userDTO.getUser_id());
            stmt.setInt(2, userDTO.getUser_id());
            ResultSet rs = stmt.executeQuery();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            while (rs.next()) {
                int currentTweetId = rs.getInt("tweet_id"); // 获取当前动态的ID
                tweetIds.add(currentTweetId); // 存储到列表中

                String content = rs.getString("tweet_content");
                Timestamp time = rs.getTimestamp("tweet_time");
                int likes = rs.getInt("tweet_likes");
                String userName = rs.getString("user_name");

                listModel.addElement(userName + " (" + sdf.format(time) + "): " +
                        content + " [点赞:" + likes + "]");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "加载动态失败", "错误", JOptionPane.ERROR_MESSAGE);
        }


        dynamicList = new JList<>(listModel);

        dynamicList.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int index = dynamicList.locationToIndex(evt.getPoint());
                if (evt.getClickCount() == 2) { // 双击点赞
                    if (index != -1 && index < tweetIds.size()) { // 添加index范围检查
                        try {
                            int selectedTweetId = tweetIds.get(index); // 获取对应索引的tweetId

                            String updateSql = "UPDATE tweet SET tweet_likes = tweet_likes + 1 WHERE tweet_id = ?";
                            PreparedStatement pstmt = connection.prepareStatement(updateSql);
                            pstmt.setInt(1, selectedTweetId); // 使用正确的tweetId
                            pstmt.executeUpdate();

                            // 刷新动态列表
                            refreshDynamicPanel();

                            JOptionPane.showMessageDialog(null, "点赞成功!", "提示", JOptionPane.INFORMATION_MESSAGE);
                        } catch (Exception ex) {
                            ex.printStackTrace();
                            JOptionPane.showMessageDialog(null, "点赞失败", "错误", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
                else if (evt.getClickCount() == 1) {
                    // 新增：单击显示评论功能
                    currentSelectedTweetId = tweetIds.get(index);
                    showCommentDialog(currentSelectedTweetId);
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(dynamicList);
        panel.add(scrollPane, BorderLayout.CENTER);

        // 评论区域
        JPanel commentPanel = new JPanel(new BorderLayout());
        commentTextArea = new JTextArea(3, 20);
        commentButton = new JButton("评论");
        commentPanel.add(new JScrollPane(commentTextArea), BorderLayout.CENTER);
        commentPanel.add(commentButton, BorderLayout.SOUTH);
        panel.add(commentPanel, BorderLayout.SOUTH);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        myDynamicbackButton = new JButton("返回");
        myDynamicbackButton.addActionListener(e -> {
            dynamicPanel.removeAll();
            dynamicPanel.add(labelPanel, BorderLayout.NORTH);
            dynamicPanel.add(buttonPanel, BorderLayout.CENTER);
            dynamicPanel.revalidate();
            dynamicPanel.repaint();
        });
        bottomPanel.add(myDynamicbackButton);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }
    //TODO：创建我的好友面板
    private JPanel createMyFriendPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        DefaultListModel<String> listModel = new DefaultListModel<>();
        try {
            String query = "SELECT u.user_id, u.user_name, u.user_CCE " +
                    "FROM user u JOIN friend f ON u.user_id = f.friend_id " +
                    "WHERE f.user_id = ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setInt(1, userDTO.getUser_id());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String friendName = rs.getString("user_name");
                double cce = rs.getDouble("user_CCE");
                listModel.addElement(friendName + " - 碳减排: " + String.format("%.1f", cce) + "kg");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "加载好友列表失败", "错误", JOptionPane.ERROR_MESSAGE);
        }

        friendList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(friendList);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        // 添加好友功能
        JPanel addFriendPanel = new JPanel();
        JTextField friendIdField = new JTextField(10);
        JButton addFriendButton = new JButton("添加好友");
        addFriendPanel.add(new JLabel("好友ID:"));
        addFriendPanel.add(friendIdField);
        addFriendPanel.add(addFriendButton);
        panel.add(addFriendPanel, BorderLayout.SOUTH);

        // 添加好友按钮事件
        addFriendButton.addActionListener(e -> {
            try {
                int friendId = Integer.parseInt(friendIdField.getText());
                addFriend(friendId);
                friendIdField.setText("");
                // 刷新好友列表
                dynamicPanel.removeAll();
                this.myFriendPanel = createMyFriendPanel();
                dynamicPanel.add(myFriendPanel, BorderLayout.CENTER);
                dynamicPanel.revalidate();
                dynamicPanel.repaint();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "请输入有效的用户ID", "错误", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel returnPanel  = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        myFriendbackButton = new JButton("返回");
        returnPanel.add(myFriendbackButton);
        bottomPanel.add(addFriendPanel, BorderLayout.WEST);
        bottomPanel.add(returnPanel, BorderLayout.EAST);
        myFriendbackButton.addActionListener(e -> {
            dynamicPanel.removeAll();
            dynamicPanel.add(labelPanel, BorderLayout.NORTH);
            dynamicPanel.add(buttonPanel, BorderLayout.CENTER);
            dynamicPanel.revalidate();
            dynamicPanel.repaint();
        });
        bottomPanel.add(myFriendbackButton);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }
    //TODO：创建发布动态面板
    private JPanel createPostPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        postTextArea = new JTextArea(10, 30);
        postTextArea.setLineWrap(true);
        panel.add(new JLabel("分享你的绿色出行体验:"));
        panel.add(new JScrollPane(postTextArea));

        JButton submitButton = new JButton("发布");
        submitButton.addActionListener(e -> postTweet());
        panel.add(submitButton);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        postbackButton = new JButton("返回");
        bottomPanel.add(postbackButton);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    //TODO： 添加按钮事件监听器
    private void addActionListeners() {
        // 主界面按钮监听器
        myDynamicButton.addActionListener(e -> {
            dynamicPanel.removeAll();
            this.myDynamicPanel = createMyDynamicPanel();
            dynamicPanel.add(myDynamicPanel, BorderLayout.CENTER);
            dynamicPanel.revalidate();
            dynamicPanel.repaint();
        });

        myFriendButton.addActionListener(e -> {
            dynamicPanel.removeAll();
            this.myFriendPanel = createMyFriendPanel();
            dynamicPanel.add(myFriendPanel, BorderLayout.CENTER);
            dynamicPanel.revalidate();
            dynamicPanel.repaint();
        });

        postButton.addActionListener(e -> {
            dynamicPanel.removeAll();
            dynamicPanel.add(postPanel, BorderLayout.CENTER);
            dynamicPanel.revalidate();
            dynamicPanel.repaint();
        });

        // 返回按钮监听器
        myDynamicbackButton.addActionListener(e -> {
            dynamicPanel.removeAll();
            dynamicPanel.add(labelPanel, BorderLayout.NORTH);
            dynamicPanel.add(buttonPanel, BorderLayout.CENTER);
            dynamicPanel.revalidate();
            dynamicPanel.repaint();
        });

        myFriendbackButton.addActionListener(e -> {
            dynamicPanel.removeAll();
            dynamicPanel.add(labelPanel, BorderLayout.NORTH);
            dynamicPanel.add(buttonPanel, BorderLayout.CENTER);
            dynamicPanel.revalidate();
            dynamicPanel.repaint();
        });

        postbackButton.addActionListener(e -> {
            dynamicPanel.removeAll();
            dynamicPanel.add(labelPanel, BorderLayout.NORTH);
            dynamicPanel.add(buttonPanel, BorderLayout.CENTER);
            dynamicPanel.revalidate();
            dynamicPanel.repaint();
        });

        // 评论按钮监听器
        commentButton.addActionListener(e -> addComment());
    }

    //TODO： 发布动态功能
    private void postTweet() {
        String content = postTextArea.getText().trim();
        if (content.isEmpty()) {
            JOptionPane.showMessageDialog(null, "动态内容不能为空", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String sql = "INSERT INTO tweet (tweet_content, tweet_time, tweet_likes, user_id) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, content);
            stmt.setTimestamp(2, new Timestamp(System.currentTimeMillis()));
            stmt.setInt(3, 0); // 初始点赞数为0
            stmt.setInt(4, userDTO.getUser_id());

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "动态发布成功", "成功", JOptionPane.INFORMATION_MESSAGE);
                postTextArea.setText("");
            } else {
                JOptionPane.showMessageDialog(null, "动态发布失败", "错误", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "动态发布失败", "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
    //TODO： 添加评论功能
    private void addComment() {
        int selectedIndex = dynamicList.getSelectedIndex();
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(null, "请先选择一条动态", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String comment = commentTextArea.getText().trim();
        if (comment.isEmpty()) {
            JOptionPane.showMessageDialog(null, "评论内容不能为空", "提示", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 这里实现评论功能，假设评论存储在tweet_reply字段中
        // 实际应用中可能需要单独的评论表
        try {
            String selected = dynamicList.getSelectedValue();
            // 这里简化处理，实际应该获取动态ID
            JOptionPane.showMessageDialog(null, "评论功能待实现", "提示", JOptionPane.INFORMATION_MESSAGE);
            commentTextArea.setText("");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "评论失败", "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
    //TODO：创建评论对话框
    private void showCommentDialog(int tweetId) {
        commentDialog = new JDialog();
        commentDialog.setTitle("评论");
        commentDialog.setSize(400, 300);
        commentDialog.setLayout(new BorderLayout());
        commentDialog.setLocationRelativeTo(dynamicPanel);

        // 创建评论输入区域
        JPanel inputPanel = new JPanel(new BorderLayout());
        commentInputArea = new JTextArea(3, 20);
        commentInputArea.setLineWrap(true);
        submitCommentButton = new JButton("发布评论");

        // 提交评论按钮事件
        submitCommentButton.addActionListener(e -> {
            String comment = commentInputArea.getText().trim();
            if (!comment.isEmpty()) {
                addCommentToDatabase(tweetId, comment);
                commentInputArea.setText("");
                loadAndDisplayComments(tweetId); // 刷新评论显示
            } else {
                JOptionPane.showMessageDialog(commentDialog, "评论内容不能为空", "提示", JOptionPane.WARNING_MESSAGE);
            }
        });

        inputPanel.add(new JScrollPane(commentInputArea), BorderLayout.CENTER);
        inputPanel.add(submitCommentButton, BorderLayout.SOUTH);

        // 创建评论显示区域
        commentsPanel = new JPanel();
        commentsPanel.setLayout(new BoxLayout(commentsPanel, BoxLayout.Y_AXIS));
        commentsPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // 加载并显示已有评论
        loadAndDisplayComments(tweetId);

        JScrollPane commentsScrollPane = new JScrollPane(commentsPanel);
        commentsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // 将组件添加到对话框
        commentDialog.add(inputPanel, BorderLayout.NORTH);
        commentDialog.add(commentsScrollPane, BorderLayout.CENTER);

        commentDialog.setVisible(true);
    }
    //TODO： 添加评论到数据库
    private void addCommentToDatabase(int tweetId, String comment) {
        try {
            String sql = "INSERT INTO tweet_comments (tweet_id, user_id, comment_content, comment_time) " +
                    "VALUES (?, ?, ?, ?)";
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, tweetId);
            pstmt.setInt(2, userDTO.getUser_id());
            pstmt.setString(3, comment);
            pstmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                JOptionPane.showMessageDialog(commentDialog, "评论发布成功", "成功", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(commentDialog, "评论发布失败", "错误", JOptionPane.ERROR_MESSAGE);
        }
    }
    //TODO： 加载并显示评论
    private void loadAndDisplayComments(int tweetId) {
        commentsPanel.removeAll(); // 清空现有评论

        try {
            String query = "SELECT tc.comment_content, tc.comment_time, u.user_name " +
                    "FROM tweet_comments tc JOIN user u ON tc.user_id = u.user_id " +
                    "WHERE tc.tweet_id = ? ORDER BY tc.comment_time DESC";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setInt(1, tweetId);
            ResultSet rs = stmt.executeQuery();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");

            while (rs.next()) {
                String userName = rs.getString("user_name");
                String content = rs.getString("comment_content");
                Timestamp time = rs.getTimestamp("comment_time");

                // 创建单个评论的显示面板
                JPanel singleCommentPanel = new JPanel();
                singleCommentPanel.setLayout(new BoxLayout(singleCommentPanel, BoxLayout.Y_AXIS));
                singleCommentPanel.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY),
                        new EmptyBorder(5, 5, 5, 5)
                ));

                JLabel userLabel = new JLabel(userName + " - " + sdf.format(time));
                userLabel.setFont(userLabel.getFont().deriveFont(Font.BOLD));

                JTextArea contentArea = new JTextArea(content);
                contentArea.setEditable(false);
                contentArea.setLineWrap(true);
                contentArea.setWrapStyleWord(true);
                contentArea.setBackground(singleCommentPanel.getBackground());

                singleCommentPanel.add(userLabel);
                singleCommentPanel.add(contentArea);
                commentsPanel.add(singleCommentPanel);
            }

            if (commentsPanel.getComponentCount() == 0) {
                commentsPanel.add(new JLabel("暂无评论", JLabel.CENTER));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            commentsPanel.add(new JLabel("加载评论失败", JLabel.CENTER));
        }

        commentsPanel.revalidate();
        commentsPanel.repaint();
    }

    //TODO： 添加好友功能
    private void addFriend(int friendId) {
        try {
            // 检查是否已经是好友
            String checkSql = "SELECT 1 FROM friend WHERE user_id = ? AND friend_id = ?";
            PreparedStatement checkStmt = connection.prepareStatement(checkSql);
            checkStmt.setInt(1, userDTO.getUser_id());
            checkStmt.setInt(2, friendId);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "该用户已经是您的好友", "提示", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            // 添加好友关系
            String sql = "INSERT INTO friend (user_id, friend_id) VALUES (?, ?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, userDTO.getUser_id());
            stmt.setInt(2, friendId);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(null, "好友添加成功", "成功", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "好友添加失败", "错误", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "好友添加失败: " + e.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void updateInfo() {

        carbonLabel.setText("碳减排总量: " +userDTO.getUser_CCE()+"kg");
    }
    //TODO：刷新我的动态和好友动态界面
    private void refreshDynamicPanel() {
        dynamicPanel.removeAll();
        this.myDynamicPanel = createMyDynamicPanel();
        dynamicPanel.add(myDynamicPanel, BorderLayout.CENTER);
        dynamicPanel.revalidate();
        dynamicPanel.repaint();
    }

    public JPanel getPanel() {
        return dynamicPanel;
    }
}