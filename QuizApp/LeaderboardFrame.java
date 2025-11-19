import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.nio.file.*;

public class LeaderboardFrame extends JFrame {
    public LeaderboardFrame() {
        setTitle("Leaderboard");
        setSize(600,500);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel hdr = new JLabel("Leaderboard");
        hdr.setFont(new Font("Segoe UI", Font.BOLD, 18)); hdr.setBounds(20,10,200,30); add(hdr);

        JTextArea ta = new JTextArea();
        ta.setEditable(false);
        ta.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JScrollPane jsp = new JScrollPane(ta);
        jsp.setBounds(20,60,540,360); add(jsp);

        try {
            List<String> lines = LeaderboardStorage.readAll();
            if (lines.isEmpty()) ta.setText("No leaderboard entries yet.");
            else {
                Collections.reverse(lines); // recent first
                StringBuilder sb = new StringBuilder();
                for (String ln : lines) sb.append(ln).append("\n");
                ta.setText(sb.toString());
            }
        } catch (Exception e) {
            ta.setText("Error reading leaderboard.");
        }

        setVisible(true);
    }
}
