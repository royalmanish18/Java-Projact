import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Quiz {

    // Scanner object to read user input from console
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Array of all questions
        String[] questions = {
                "What is the capital of India?",
                "2 + 2 = ?",
                "Which language runs on JVM?",
                "Who is the father of Java?",
                "The Sun rises in the East. (true/false)",
                "HTML stands for Hyper Text Markup Language. (true/false)",
                "Which animal is known as the Ship of the Desert?",
                "Which gas do plants absorb from the atmosphere?",
                "Type the name of the programming language created by Guido van Rossum:",
                "The Earth is flat. (true/false)"
        };

        // Options for multiple choice questions (MCQ)
        String[][] options = {
                {"1) Delhi", "2) Mumbai", "3) Kolkata", "4) Chennai"},
                {"1) 2", "2) 4", "3) 6", "4) 8"},
                {"1) Python", "2) C++", "3) Java", "4) Ruby"},
                {"1) James Gosling", "2) Dennis Ritchie", "3) Bill Gates", "4) Mark Zuckerberg"},
                {}, // True/False questions have no options
                {},
                {"1) Camel", "2) Horse", "3) Elephant", "4) Cow"},
                {"1) Oxygen", "2) Carbon Dioxide", "3) Nitrogen", "4) Hydrogen"},
                {}, // Text input question has no options
                {}
        };

        // Correct answer indexes for MCQs; -1 means not an MCQ
        int[] mcqAnswers = {0, 1, 2, 0, -1, -1, 0, 1, -1, -1};

        // Correct answers for True/False questions
        String[] tfAnswers = {"", "", "", "", "true", "true", "", "", "", "false"};

        // Correct answer for text input question
        String[] textAnswers = {"python"};

        // Array to shuffle questions randomly
        Integer[] order = {0,1,2,3,4,5,6,7,8,9};
        Collections.shuffle(Arrays.asList(order));

        // Initialize score and counters
        int score = 0;
        int wrongCount = 0; // count wrong answers for point deduction
        int textIndex = 0;  // counter for text input answers

        System.out.println("-- Start Quiz --\n");

        // Loop through all questions
        for(int i=0; i<questions.length; i++){
            int qIndex = order[i]; // get shuffled question index
            System.out.println("Question " + (i+1) + ": " + questions[qIndex]);

            // ------------------- MCQ Questions -------------------
            if(mcqAnswers[qIndex] != -1){
                // Print all options
                System.out.println(options[qIndex][0]);
                System.out.println(options[qIndex][1]);
                System.out.println(options[qIndex][2]);
                System.out.println(options[qIndex][3]);

                System.out.print("Your Option (1-4): ");
                int userChoice = sc.nextInt() - 1; // subtract 1 for array index

                // Check if answer is correct
                if(userChoice == mcqAnswers[qIndex]){
                    System.out.println("✔ Correct!\n");
                    score++;
                } else {
                    // Show correct answer
                    String correctAns = options[qIndex][mcqAnswers[qIndex]].substring(3);
                    System.out.println("✘ Wrong! Correct Answer: " + correctAns + "\n");

                    wrongCount++;
                    System.out.println("⚠️ Wrong answers so far: " + wrongCount);

                    // Deduct 1 point after 4 wrong answers
                    if(wrongCount == 4){
                        score--;
                        wrongCount = 0;
                        System.out.println("⚠️ 4 wrong answers! 1 point deducted. Current Score: " + score + "\n");
                    }
                }
            }

            // ------------------- True/False Questions -------------------
            else if(questions[qIndex].toLowerCase().contains("true/false")){
                System.out.print("Enter true or false: ");
                String userTF = sc.next().toLowerCase();

                if(userTF.equals(tfAnswers[qIndex])){
                    System.out.println("✔ Correct!\n");
                    score++;
                } else {
                    System.out.println("✘ Wrong! Correct Answer: " + tfAnswers[qIndex] + "\n");

                    wrongCount++;
                    System.out.println("⚠️ Wrong answers so far: " + wrongCount);

                    // Deduct 1 point after 4 wrong answers
                    if(wrongCount == 4){
                        score--;
                        wrongCount = 0;
                        System.out.println("⚠️ 4 wrong answers! 1 point deducted. Current Score: " + score + "\n");
                    }
                }
            }

            // ------------------- Text Input Question -------------------
            else if(qIndex == 8){
                System.out.print("Your Answer: ");
                sc.nextLine(); // consume leftover newline
                String userText = sc.nextLine().trim().toLowerCase();

                if(userText.equals(textAnswers[textIndex])){
                    System.out.println("✔ Correct!\n");
                    score++;
                } else {
                    System.out.println("✘ Wrong! Correct Answer: " + textAnswers[textIndex] + "\n");

                    wrongCount++;
                    System.out.println("⚠️ Wrong answers so far: " + wrongCount);

                    // Deduct 1 point after 4 wrong answers
                    if(wrongCount == 4){
                        score--;
                        wrongCount = 0;
                        System.out.println("⚠️ 4 wrong answers! 1 point deducted. Current Score: " + score + "\n");
                    }
                }
                textIndex++; // move to next text answer
            }
        }

        // ------------------- Quiz Finished -------------------
        System.out.println("----- QUIZ FINISHED -----");
        System.out.println("Your Score: " + score + " / " + questions.length);

        // Calculate percentage
        double percentage = (score * 100.0) / questions.length;
        System.out.println("Percentage: " + percentage + "%");

        // ------------------- Enhanced Feedback -------------------
        if (percentage < 40) {
            System.out.println("❌ Status: FAIL");
        } else if (percentage < 60) {
            System.out.println("🎉 Status: PASS – Good");
        } else if (percentage < 80) {
            System.out.println("🎉 Status: PASS – Very Good");
        } else if (percentage < 100) {
            System.out.println("🎉 Status: PASS – Excellent");
        } else { // 100%
            System.out.println("🎉 Status: PASS – Perfect!");
        }
    }
}
