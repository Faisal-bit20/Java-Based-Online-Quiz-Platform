import javax.swing.*;
import java.awt.*;

public class AddQuestionDialog extends JDialog {
    public AddQuestionDialog(JFrame owner, String category, DefaultListModel<String> qModel) {
        super(owner, "Add Question - " + category, true);
        setSize(520,420);
        setLocationRelativeTo(owner);
        setLayout(null);

        JTextArea qField = new JTextArea(); qField.setLineWrap(true); qField.setWrapStyleWord(true);
        qField.setBounds(20,20,460,80); add(qField);

        JTextField A = new JTextField(); A.setBounds(20,110,220,30); add(A);
        JTextField B = new JTextField(); B.setBounds(260,110,220,30); add(B);
        JTextField C = new JTextField(); C.setBounds(20,160,220,30); add(C);
        JTextField D = new JTextField(); D.setBounds(260,160,220,30); add(D);
        JTextField corr = new JTextField(); corr.setBounds(20,210,120,30); add(corr);
        JLabel hint = new JLabel("Correct option (A/B/C/D)"); hint.setBounds(150,210,220,30); add(hint);

        JButton save = new JButton("Add"); save.setBounds(190,280,140,36); add(save);

        save.addActionListener(e -> {
            String q = qField.getText().trim();
            String a = A.getText().trim(), b = B.getText().trim(), c = C.getText().trim(), d = D.getText().trim();
            String cc = corr.getText().trim().toUpperCase();
            if (q.isEmpty() || a.isEmpty() || b.isEmpty() || c.isEmpty() || d.isEmpty() || cc.isEmpty()) {
                JOptionPane.showMessageDialog(this,"All fields required"); return;
            }
            char correct = cc.charAt(0);
            Question qq = new Question(q,a,b,c,d,correct);
            QuestionStorage.categories.get(category).add(qq);
            qModel.addElement(qq.question);
            QuestionStorage.saveQuestionsToFile();
            JOptionPane.showMessageDialog(this,"Question added");
            dispose();
        });

        setVisible(true);
    }
}
