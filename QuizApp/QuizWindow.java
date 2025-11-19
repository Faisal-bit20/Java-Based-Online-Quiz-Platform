import javax.swing.*;
import java.awt.*;
import java.util.*;
import javax.swing.Timer;

public class QuizWindow extends JFrame {
    String user;
    String category;
    ArrayList<Question> qList;
    int index = 0;
    Map<Integer, Character> answers = new HashMap<>();
    JLabel qLabel, timerLabel;
    JRadioButton rA, rB, rC, rD;
    ButtonGroup group;
    Timer swingTimer;
    int timePerQuestion = 30; // sec
    int timeLeft = 0;

    public QuizWindow(String user, String category, ArrayList<Question> list) {
        this.user = user; this.category = category;
        this.qList = list;
        Collections.shuffle(qList);

        setTitle("Quiz - " + category);
        setSize(800,500);
        setLocationRelativeTo(null);
        setLayout(null);

        qLabel = new JLabel(); qLabel.setBounds(20,60,740,80); add(qLabel);
        rA = new JRadioButton(); rA.setBounds(20,160,740,30); add(rA);
        rB = new JRadioButton(); rB.setBounds(20,200,740,30); add(rB);
        rC = new JRadioButton(); rC.setBounds(20,240,740,30); add(rC);
        rD = new JRadioButton(); rD.setBounds(20,280,740,30); add(rD);
        group = new ButtonGroup(); group.add(rA); group.add(rB); group.add(rC); group.add(rD);

        timerLabel = new JLabel("Time Left: --"); timerLabel.setBounds(650,10,120,30); add(timerLabel);

        JButton prev = new JButton("Previous"); prev.setBounds(150,360,120,36); add(prev);
        JButton next = new JButton("Next"); next.setBounds(300,360,120,36); add(next);
        JButton finish = new JButton("Finish"); finish.setBounds(460,360,120,36); add(finish);
        JButton restart = new JButton("Restart"); restart.setBounds(600,360,120,36); add(restart);

        prev.addActionListener(e -> { saveAnswer(); if (index>0) { index--; loadQuestion(); } });
        next.addActionListener(e -> { saveAnswer(); if (index < qList.size()-1) { index++; loadQuestion(); } });
        finish.addActionListener(e -> { saveAnswer(); finishQuiz(); });
        restart.addActionListener(e -> { if (JOptionPane.showConfirmDialog(this,"Restart?")==JOptionPane.YES_OPTION) { Collections.shuffle(qList); index=0; answers.clear(); loadQuestion(); } });

        loadQuestion();
        setVisible(true);
    }

    void loadQuestion() {
        Question q = qList.get(index);
        qLabel.setText("<html><b>Q"+(index+1)+":</b> "+q.question+"</html>");
        rA.setText("A) " + q.A); rB.setText("B) " + q.B); rC.setText("C) " + q.C); rD.setText("D) " + q.D);
        group.clearSelection();
        Character prev = answers.get(index);
        if (prev != null) {
            switch(prev) {
                case 'A': rA.setSelected(true); break;
                case 'B': rB.setSelected(true); break;
                case 'C': rC.setSelected(true); break;
                case 'D': rD.setSelected(true); break;
            }
        }
        // timer
        if (swingTimer != null) swingTimer.stop();
        timeLeft = timePerQuestion;
        timerLabel.setText("Time Left: " + timeLeft + "s");
        swingTimer = new Timer(1000, ev -> {
            timeLeft--; timerLabel.setText("Time Left: " + timeLeft + "s");
            if (timeLeft <= 0) {
                swingTimer.stop();
                saveAnswer();
                if (index < qList.size()-1) { index++; loadQuestion(); }
                else finishQuiz();
            }
        });
        swingTimer.start();
    }

    void saveAnswer() {
        char chosen = 'X';
        if (rA.isSelected()) chosen='A';
        else if (rB.isSelected()) chosen='B';
        else if (rC.isSelected()) chosen='C';
        else if (rD.isSelected()) chosen='D';
        if (chosen!='X') answers.put(index, chosen);
    }

    void finishQuiz() {
        if (swingTimer != null) swingTimer.stop();
        int score=0;
        for (int i=0;i<qList.size();i++) {
            Character a = answers.get(i);
            if (a!=null && a == qList.get(i).correct) score++;
        }
        LeaderboardStorage.appendEntry(user, category, score, qList.size());
        dispose();
        new ResultReviewFrame(user, category, qList, answers, score);
    }
}
