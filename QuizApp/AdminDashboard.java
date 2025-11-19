import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.*;

public class AdminDashboard extends JFrame {
    public AdminDashboard(String adminUser) {
        setTitle("Admin Dashboard - " + adminUser);
        setSize(900,600);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel hdr = new JLabel("Admin Panel");
        hdr.setFont(new Font("Segoe UI", Font.BOLD, 20));
        hdr.setBounds(20,10,300,30);
        add(hdr);

        DefaultListModel<String> catModel = new DefaultListModel<>();
        for (String cat : QuestionStorage.categories.keySet()) catModel.addElement(cat);
        JList<String> catList = new JList<>(catModel);
        catList.setBounds(20,60,220,360);
        add(catList);

        DefaultListModel<String> qModel = new DefaultListModel<>();
        JList<String> qList = new JList<>(qModel);
        qList.setBounds(260,60,600,360);
        add(qList);

        JButton addCat = new JButton("Add Category"); addCat.setBounds(20,430,220,36); add(addCat);
        JButton addQ = new JButton("Add Question"); addQ.setBounds(260,430,140,36); add(addQ);
        JButton delQ = new JButton("Delete Question"); delQ.setBounds(420,430,160,36); add(delQ);
        JButton save = new JButton("Save"); save.setBounds(600,430,140,36); add(save);
        JButton viewLB = new JButton("Leaderboard"); viewLB.setBounds(760,10,110,28); add(viewLB);

        // selection will show questions for category
        catList.addListSelectionListener(e -> {
            String sel = catList.getSelectedValue();
            qModel.clear();
            if (sel != null) {
                ArrayList<Question> list = QuestionStorage.categories.getOrDefault(sel, new ArrayList<>());
                for (Question qq : list) qModel.addElement(qq.question);
            }
        });

        addCat.addActionListener(e -> {
            String name = JOptionPane.showInputDialog(this,"Category name:");
            if (name!=null && !name.trim().isEmpty()) {
                QuestionStorage.categories.put(name.trim(), new ArrayList<>());
                catModel.addElement(name.trim());
            }
        });

        addQ.addActionListener(e -> {
            String cat = catList.getSelectedValue();
            if (cat == null) { JOptionPane.showMessageDialog(this,"Select category first"); return; }
            new AddQuestionDialog(this, cat, qModel);
        });

        delQ.addActionListener(e -> {
            String cat = catList.getSelectedValue();
            int idx = qList.getSelectedIndex();
            if (cat==null || idx<0) { JOptionPane.showMessageDialog(this,"Select question to delete"); return; }
            QuestionStorage.categories.get(cat).remove(idx);
            qModel.remove(idx);
        });

        save.addActionListener(e -> {
            QuestionStorage.saveQuestionsToFile();
            JOptionPane.showMessageDialog(this,"Saved to " + QuestionStorage.QUESTIONS_FILE);
        });

        viewLB.addActionListener(e -> new LeaderboardFrame());

        setVisible(true);
    }
}
