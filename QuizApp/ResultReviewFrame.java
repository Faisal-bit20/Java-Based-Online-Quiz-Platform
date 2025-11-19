import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.awt.print.*;

public class ResultReviewFrame extends JFrame {
    public ResultReviewFrame(String user, String category, ArrayList<Question> qList, Map<Integer, Character> answers, int score) {
        setTitle("Result & Review");
        setSize(900,700);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel hdr = new JLabel("Result Summary");
        hdr.setFont(new Font("Segoe UI", Font.BOLD, 18)); hdr.setBounds(20,10,300,30); add(hdr);

        double percent = (score * 100.0 / qList.size());
        JLabel summary = new JLabel("<html>User: " + user + " &nbsp;&nbsp; Category: " + category +
                "<br/>Score: " + score + " / " + qList.size() + " &nbsp; (" + String.format("%.2f", percent) + "%)</html>");
        summary.setBounds(20,50,500,60); add(summary);

        JButton exportTxt = new JButton("Export Result (txt)");
        exportTxt.setBounds(20,120,180,36); add(exportTxt);

        JButton printBtn = new JButton("Print / Save as PDF");
        printBtn.setBounds(220,120,180,36); add(printBtn);

        JButton lbBtn = new JButton("View Leaderboard");
        lbBtn.setBounds(420,120,160,36); add(lbBtn);

        JButton restart = new JButton("Restart App");
        restart.setBounds(600,120,140,36); add(restart);

        JPanel review = new JPanel();
        review.setLayout(new BoxLayout(review, BoxLayout.Y_AXIS));
        review.setBackground(Color.WHITE);

        for (int i=0;i<qList.size();i++) {
            Question q = qList.get(i);
            Character ans = answers.get(i);
            String ansStr = ans==null ? "No Answer" : ans.toString();
            JPanel p = new JPanel(null);
            p.setPreferredSize(new Dimension(820,120));
            p.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
            p.setBackground(ans!=null && ans==q.correct ? new Color(230,255,230) : new Color(255,235,235));

            JLabel qLbl = new JLabel("<html><b>Q"+(i+1)+":</b> " + q.question + "</html>");
            qLbl.setBounds(10,5,780,40); p.add(qLbl);
            JLabel your = new JLabel("Your answer: " + ansStr); your.setBounds(10,50,200,20); p.add(your);
            JLabel corr = new JLabel("Correct: " + q.correct); corr.setBounds(220,50,200,20); p.add(corr);
            JLabel opts = new JLabel("Options: A)"+q.A+" | B)"+q.B+" | C)"+q.C+" | D)"+q.D);
            opts.setBounds(10,75,780,30); p.add(opts);

            review.add(p);
        }

        JScrollPane jsp = new JScrollPane(review);
        jsp.setBounds(20,180,840,440); add(jsp);

        exportTxt.addActionListener(e -> {
            String filename = "results_" + user + "_" + System.currentTimeMillis() + ".txt";
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
                bw.write("User: " + user + " | Category: " + category + "\n");
                bw.write("Score: " + score + " / " + qList.size() + " (" + String.format("%.2f", percent) + "%)\n\n");
                for (int i=0;i<qList.size();i++) {
                    Question q = qList.get(i);
                    Character ans = answers.get(i);
                    String ansStr = ans==null? "No Answer": ans.toString();
                    bw.write("Q"+(i+1)+": "+q.question+"\n");
                    bw.write("Your: " + ansStr + "  Correct: " + q.correct + "\n");
                    bw.write("Options: A)"+q.A+" B)"+q.B+" C)"+q.C+" D)"+q.D+"\n\n");
                }
                JOptionPane.showMessageDialog(this, "Saved to " + filename);
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error saving file"); }
        });

        printBtn.addActionListener(e -> {
            PrinterJob pj = PrinterJob.getPrinterJob();
            pj.setJobName("Quiz Result Print");
            pj.setPrintable(new Printable() {
                @Override
                public int print(Graphics pg, PageFormat pf, int pageNum) {
                    if (pageNum > 0) return Printable.NO_SUCH_PAGE;
                    Graphics2D g2 = (Graphics2D) pg;
                    g2.translate(pf.getImageableX(), pf.getImageableY());
                    review.printAll(g2);
                    return Printable.PAGE_EXISTS;
                }
            });
            if (pj.printDialog()) {
                try { pj.print(); } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Print error: " + ex.getMessage()); }
            }
        });

        lbBtn.addActionListener(e -> new LeaderboardFrame());
        restart.addActionListener(e -> { dispose(); new LoginFrame(); });

        setVisible(true);
    }
}
