import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    public RegisterFrame() {
        setTitle("Register - QuizApp");
        setSize(420,320);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel hdr = new JLabel("Create Account");
        hdr.setFont(new Font("Segoe UI", Font.BOLD, 18));
        hdr.setBounds(130,20,200,30);
        add(hdr);

        JLabel uLbl = new JLabel("Username");
        uLbl.setBounds(40,80,100,20); add(uLbl);
        JTextField uField = new JTextField();
        uField.setBounds(140,80,220,28); add(uField);

        JLabel pLbl = new JLabel("Password");
        pLbl.setBounds(40,130,100,20); add(pLbl);
        JPasswordField pField = new JPasswordField();
        pField.setBounds(140,130,220,28); add(pField);

        JButton create = new JButton("Register");
        create.setBounds(130,190,150,36);
        create.setBackground(new Color(45,118,232));
        create.setForeground(Color.WHITE);
        add(create);

        create.addActionListener(e -> {
            String u = uField.getText().trim(), p = new String(pField.getPassword()).trim();
            if (u.isEmpty() || p.isEmpty()) { JOptionPane.showMessageDialog(this,"All fields required"); return; }
            if (QuestionStorage.users.containsKey(u)) { JOptionPane.showMessageDialog(this,"User exists"); return; }
            QuestionStorage.users.put(u,p);
            QuestionStorage.roles.put(u,"USER");
            QuestionStorage.saveUsers();
            JOptionPane.showMessageDialog(this,"Registered. Please login.");
            dispose();
        });

        setVisible(true);
    }
}
