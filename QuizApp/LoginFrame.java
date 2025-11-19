import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {
    JTextField userField;
    JPasswordField passField;

    public LoginFrame() {
        setTitle("QuizApp — Login");
        setSize(520, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // left panel style
        JPanel left = new JPanel();
        left.setBackground(new Color(45,118,232));
        left.setBounds(0,0,200,360);
        left.setLayout(null);
        add(left);

        JLabel logo = new JLabel("QuizApp");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        logo.setBounds(30, 40, 200, 40);
        left.add(logo);

        // right panel
        JPanel right = new JPanel(null);
        right.setBounds(200,0,320,360);
        add(right);

        JLabel title = new JLabel("Welcome");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBounds(120,20,150,30);
        right.add(title);

        userField = new JTextField();
        userField.setBounds(50,80,220,30);
        right.add(userField);
        JLabel uLbl = new JLabel("Username");
        uLbl.setBounds(50,60,100,20); right.add(uLbl);

        passField = new JPasswordField();
        passField.setBounds(50,140,220,30);
        right.add(passField);
        JLabel pLbl = new JLabel("Password");
        pLbl.setBounds(50,120,100,20); right.add(pLbl);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(50,200,220,36);
        loginBtn.setBackground(new Color(45,118,232));
        loginBtn.setForeground(Color.WHITE);
        right.add(loginBtn);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(50,250,100,30);
        right.add(registerBtn);

        JButton guestBtn = new JButton("Guest");
        guestBtn.setBounds(170,250,100,30);
        right.add(guestBtn);

        // actions
        loginBtn.addActionListener(e -> doLogin());
        registerBtn.addActionListener(e -> new RegisterFrame());
        guestBtn.addActionListener(e -> {
            dispose();
            new UserDashboard("Guest");
        });

        // Load users on start
        QuestionStorage.loadQuestionsFromFileAndUsers();

        setVisible(true);
    }

    private void doLogin() {
        String u = userField.getText().trim();
        String p = new String(passField.getPassword()).trim();
        if (u.isEmpty() || p.isEmpty()) { JOptionPane.showMessageDialog(this,"Enter username and password"); return; }
        if (QuestionStorage.users.containsKey(u) && QuestionStorage.users.get(u).equals(p)) {
            dispose();
            String role = QuestionStorage.roles.getOrDefault(u,"USER");
            if ("ADMIN".equals(role)) new AdminDashboard(u);
            else new UserDashboard(u);
        } else {
            JOptionPane.showMessageDialog(this,"Invalid credentials");
        }
    }
}
