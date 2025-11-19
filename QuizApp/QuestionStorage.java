import java.io.*;
import java.util.*;

/*
 Responsible for storing users, roles, categories & questions.
 Data files:
 - questions.dat (serialized categories map)
 - users.dat (serialized users + roles)
*/

public class QuestionStorage {
    public static final String QUESTIONS_FILE = "questions.dat";
    public static final String USERS_FILE = "users.dat";

    // In-memory
    public static LinkedHashMap<String, ArrayList<Question>> categories = new LinkedHashMap<>();
    public static HashMap<String, String> users = new HashMap<>();
    public static HashMap<String, String> roles = new HashMap<>();

    // Save / Load questions
    public static void saveQuestionsToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(QUESTIONS_FILE))) {
            oos.writeObject(categories);
        } catch (Exception e) {
            System.err.println("Save questions error: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadQuestionsFromFile() {
        File f = new File(QUESTIONS_FILE);
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            Object obj = ois.readObject();
            if (obj instanceof LinkedHashMap) {
                categories = (LinkedHashMap<String, ArrayList<Question>>) obj;
            }
        } catch (Exception e) {
            System.err.println("Load questions error: " + e.getMessage());
        }
    }

    // Users persistence
    public static void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USERS_FILE))) {
            oos.writeObject(users);
            oos.writeObject(roles);
        } catch (Exception e) {
            System.err.println("Save users error: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadUsers() {
        File f = new File(USERS_FILE);
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            Object u = ois.readObject();
            Object r = ois.readObject();
            if (u instanceof HashMap && r instanceof HashMap) {
                users = (HashMap<String, String>) u;
                roles = (HashMap<String, String>) r;
            }
        } catch (Exception e) {
            System.err.println("Load users error: " + e.getMessage());
        }
    }

    // called at startup
    public static void loadQuestionsFromFileAndUsers() {
        loadQuestionsFromFile();
        loadUsers();
    }

    public static void loadDefaultCategories() {
        categories.put("Java", new ArrayList<>());
        categories.put("General Knowledge", new ArrayList<>());
        categories.put("Aptitude", new ArrayList<>());

        categories.get("Java").add(new Question("What does JVM stand for?",
                "Java Virtual Machine","Java Vendor Model","Java Very Much","None",'A'));
        categories.get("Java").add(new Question("Which keyword is used for inheritance in Java?",
                "implements","extends","import","super", 'B'));
        categories.get("General Knowledge").add(new Question("Who discovered penicillin?",
                "Alexander Fleming","Marie Curie","Isaac Newton","Albert Einstein",'A'));
        categories.get("Aptitude").add(new Question("If 5x = 20, x = ?",
                "2","3","4","5",'C'));

        saveQuestionsToFile();
    }

    // convenience wrapper to follow earlier naming
    public static void loadQuestionsFromFile() {
        loadQuestionsFromFileAndUsers();
    }
}
