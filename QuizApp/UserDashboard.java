import javax.swing.*;
import java.awt.*;
import java.util.*;

public class UserDashboard extends JFrame {
    public UserDashboard(String username) {
        setTitle("QuizApp - Dashboard (" + username + ")");
        setSize(900,600);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel hdr = new JLabel("Welcome, " + username);
        hdr.setFont(new Font("Segoe UI", Font.BOLD, 18));
        hdr.setBounds(20,10,300,30);
        add(hdr);

        DefaultListModel<String> cm = new DefaultListModel<>();
        QuestionStorage.categories.keySet().forEach(cm::addElement);
        JList<String> catList = new JList<>(cm);
        catList.setBounds(20,90,220,360);
        add(catList);

        JButton startBtn = new JButton("Start Quiz");
        startBtn.setBounds(260,120,200,36);
        add(startBtn);

        JButton lb = new JButton("Leaderboard");
        lb.setBounds(260,180,200,36);
        add(lb);

        JButton logout = new JButton("Logout");
        logout.setBounds(260,240,200,36);
        add(logout);

        startBtn.addActionListener(e -> {
            String cat = catList.getSelectedValue();
            if (cat==null) { JOptionPane.showMessageDialog(this,"Select category"); return; }
            ArrayList<Question> list = new ArrayList<>(QuestionStorage.categories.get(cat));
            if (list.isEmpty()) { JOptionPane.showMessageDialog(this,"No questions in category"); return; }
            dispose();
            new QuizWindow(username, cat, list);
        });

        lb.addActionListener(e -> new LeaderboardFrame());

        logout.addActionListener(e -> { dispose(); new LoginFrame(); });

        setVisible(true);
    }
}
