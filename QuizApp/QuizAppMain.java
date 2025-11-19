import javax.swing.*;

public class QuizAppMain {
    public static void main(String[] args) {
        // Initialize data
        QuestionStorage.loadQuestionsFromFile();
        LeaderboardStorage.init();

        // Default admin account (if not present)
        if (!QuestionStorage.users.containsKey("admin")) {
            QuestionStorage.users.put("admin", "admin123");
            QuestionStorage.roles.put("admin", "ADMIN");
            QuestionStorage.saveUsers(); // persist default admin
        }

        // If no categories loaded, load defaults
        if (QuestionStorage.categories.isEmpty()) {
            QuestionStorage.loadDefaultCategories();
            QuestionStorage.saveQuestionsToFile();
        }

        // Launch UI on EDT
        SwingUtilities.invokeLater(() -> {
            new LoginFrame();
        });
    }
}
