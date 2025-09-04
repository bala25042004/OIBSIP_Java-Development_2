import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

class User {
    private String username;
    private String password;
    private String profileName;

    public User(String username, String password, String profileName) {
        this.username = username;
        this.password = password;
        this.profileName = profileName;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getProfileName() { return profileName; }

    public void setPassword(String password) { this.password = password; }
    public void setProfileName(String profileName) { this.profileName = profileName; }
}

class Question {
    String questionText;
    String[] options;
    int correctAnswerIndex;

    public Question(String questionText, String[] options, int correctAnswerIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
    }
}

public class OnlineExamination {

    private static Map<String, User> users = new HashMap<>();
    private static User currentUser = null;
    private static Scanner scanner = new Scanner(System.in);
    private static Timer examTimer;
    private static boolean timeUp = false;

    public static void main(String[] args) {
       
        users.put("student", new User("student", "pass123", "Bala"));

        System.out.println("--- Welcome to the Online Examination System ---");

        while (true) {
            if (currentUser == null) {
                login();
            } else {
                showMenu();
            }
        }
    }

    private static void login() {
        System.out.print("\nEnter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (users.containsKey(username) && users.get(username).getPassword().equals(password)) {
            currentUser = users.get(username);
            System.out.println("\nLogin successful! Welcome, " + currentUser.getProfileName());
        } else {
            System.out.println("\nInvalid username or password. Please try again.");
        }
    }

    private static void showMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Start Exam");
        System.out.println("2. Update Profile");
        System.out.println("3. Logout");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine();
        switch (choice) {
            case "1":
                startExam();
                break;
            case "2":
                updateProfile();
                break;

            case "3":
                logout();
                break;
            default:
                System.out.println("Invalid option. Please choose again.");
        }
    }

    private static void startExam() {
        timeUp = false;
        int examDurationSeconds = 60; // 1 minute for the exam
        
        Question[] questions = {
            new Question("What is the capital of France?", new String[]{"A. Berlin", "B. Madrid", "C. Paris", "D. Rome"}, 2),
            new Question("Which planet is known as the Red Planet?", new String[]{"A. Earth", "B. Mars", "C. Jupiter", "D. Venus"}, 1),
            new Question("What is the main component of the sun?", new String[]{"A. Oxygen", "B. Helium", "C. Hydrogen", "D. Carbon"}, 2)
        };
        
        int[] userAnswers = new int[questions.length];
        
       
        examTimer = new Timer();
        examTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                timeUp = true;
                System.out.println("\n\n--- Time's up! Auto-submitting... ---");
            }
        }, examDurationSeconds * 1000);

        System.out.println("\n--- Exam Started ---");
        System.out.printf("You have %d seconds to complete the exam.\n", examDurationSeconds);

        for (int i = 0; i < questions.length; i++) {
            if (timeUp) break;
            
            System.out.printf("\nQuestion %d: %s\n", (i + 1), questions[i].questionText);
            for (String option : questions[i].options) {
                System.out.println(option);
            }
            
            System.out.print("Your answer (A, B, C, or D): ");
            String answer = scanner.nextLine().toUpperCase();
            
            if (timeUp) break;

            if (answer.equals("A")) userAnswers[i] = 0;
            else if (answer.equals("B")) userAnswers[i] = 1;
            else if (answer.equals("C")) userAnswers[i] = 2;
            else if (answer.equals("D")) userAnswers[i] = 3;
            else userAnswers[i] = -1;
        }
        
        examTimer.cancel(); 

       
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            if (userAnswers[i] == questions[i].correctAnswerIndex) {
                score++;
            }
        }
        
        System.out.println("\n--- Exam Finished ---");
        System.out.printf("Your final score is: %d out of %d\n", score, questions.length);
    }
    
    private static void updateProfile() {
        System.out.println("\n--- Update Profile ---");
        System.out.print("Enter new profile name (or press Enter to keep '" + currentUser.getProfileName() + "'): ");
        String newName = scanner.nextLine();
        if (!newName.isEmpty()) {
            currentUser.setProfileName(newName);
            System.out.println("Profile name updated successfully.");
        }

        System.out.print("Enter new password (or press Enter to keep it unchanged): ");
        String newPassword = scanner.nextLine();
        if (!newPassword.isEmpty()) {
            currentUser.setPassword(newPassword);
            System.out.println("Password updated successfully.");
        }
    }

    private static void logout() {
        System.out.println("\n" + currentUser.getProfileName() + " has been logged out.");
        currentUser = null; // Clear the current session
    }
}
