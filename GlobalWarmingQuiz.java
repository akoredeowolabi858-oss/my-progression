
import java.util.Scanner;

public class GlobalWarmingQuiz {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int score = 0;

        String[] questions = {
            "1. Which Nigerian food is made from cassava?",
            "2. Which food is commonly eaten with Egusi soup?",
            "3. Which Nigerian dish is made with rice, tomatoes and pepper?",
            "4. Which of these is a popular Nigerian swallow?",
            "5. Which Nigerian snack is made from beans?"
        };

        String[][] options = {
            {"1. Amala", "2. Garri", "3. Yam", "4. Beans"},
            {"1. Bread", "2. Jollof rice", "3. Pounded yam", "4. Akara"},
            {"1. Moi moi", "2. Jollof rice", "3. Eba", "4. Suya"},
            {"1. Eba", "2. Chin chin", "3. Puff puff", "4. Meat pie"},
            {"1. Akara", "2. Kilishi", "3. Dodo", "4. Kuli kuli"}
        };

        int[] answers = {2, 3, 2, 1, 1};

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n" + questions[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println(options[i][j]);
            }

            System.out.print("Enter your answer (1-4): ");
            int choice = input.nextInt();

            while (choice < 1 || choice > 4) {
                System.out.print("Invalid choice. Enter 1-4: ");
                choice = input.nextInt();
            }

            if (choice == answers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Incorrect.");
            }
        }

        System.out.println("\nYour score: " + score + " out of 5");

        if (score == 5) {
            System.out.println("Excellent");
        } else if (score == 4) {
            System.out.println("Very good");
        } else {
            System.out.println(
                "Time to brush up on your knowledge of Nigerian foods"
            );
        }

        
    }
}

