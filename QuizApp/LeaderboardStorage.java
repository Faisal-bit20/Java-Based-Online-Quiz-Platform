import java.io.*;
import java.nio.file.*;
import java.util.*;

public class LeaderboardStorage {
    public static final String LEADERBOARD_FILE = "leaderboard.txt";

    public static void init() {
        try {
            File f = new File(LEADERBOARD_FILE);
            if (!f.exists()) f.createNewFile();
        } catch (Exception e) {
            System.err.println("Leaderboard init error: " + e.getMessage());
        }
    }

    public static void appendEntry(String user, String category, int score, int total) {
        double percent = (score * 100.0 / total);
        String ts = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String line = String.format("%s | %s | %d/%d | %.2f%% | %s%n", user, category, score, total, percent, ts);
        try {
            Files.write(Paths.get(LEADERBOARD_FILE), line.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (Exception e) {
            System.err.println("Append leaderboard error: " + e.getMessage());
        }
    }

    public static List<String> readAll() {
        try {
            List<String> lines = Files.readAllLines(Paths.get(LEADERBOARD_FILE));
            return lines;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
