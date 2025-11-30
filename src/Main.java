import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static int score = 0;
    static boolean answerGiven = false;
    static boolean timeUp = false;

    public static void main(String[] args) throws Exception {

        String[] questions = {
                "What is the capital of India?",
                "2 + 2 = ?",
                "Which language runs on JVM?",
                "Who is the father of Java?"
        };

        String[][] options = {
                {"1) Delhi", "2) Mumbai", "3) Kolkata", "4) Chennai"},
                {"1) 2", "2) 4", "3) 6", "4) 8"},
                {"1) Python", "2) C++", "3) Java", "4) Ruby"},
                {"1) James Gosling", "2) Dennis Ritchie", "3) Bill Gates", "4) Mark Zuckerberg"}
        };

        int[] answers = {1, 2, 3, 1};

        Integer[] order = {0, 1, 2, 3};
        Collections.shuffle(Arrays.asList(order));

        System.out.println("\n========== JAVA QUIZ ==========\n");

        int questionNumber = 1;

        for (int q : order) {
            askQuestion(questionNumber, questions[q], options[q], answers[q]);
            loadingAnimation();
            questionNumber++;
        }

        System.out.println("\n========== RESULT ==========");
        System.out.println("Your Score: " + score + " / " + questions.length);
        System.out.println("============================");
    }


    // ==============================
    // ASK QUESTION FUNCTION
    // ==============================
    static void askQuestion(int number, String question, String[] options, int correct) throws Exception {

        answerGiven = false;
        timeUp = false;

        System.out.println("\n--------------------------------");
        System.out.println("Q" + number + ") " + question);

        for (String opt : options) System.out.println(opt);

        System.out.println("\nEnter your answer :");

        // userAnswer ko AtomicInteger bana diya
        AtomicInteger userAnswer = new AtomicInteger(-1);

        // -------------------------
        // TIMER THREAD
        // -------------------------
        Thread timer = new Thread(() -> {
            try {
                for (int t = 10; t >= 1; t--) {
                    if (answerGiven) return;

                    System.out.print("\rTime Left: " + t + " sec ");
                    Thread.sleep(3000);
                }
                timeUp = true;
            } catch (Exception e) {}
        });

        timer.start();

        // -------------------------
        // USER INPUT THREAD
        // -------------------------
        Thread inputThread = new Thread(() -> {
            try {
                System.out.print("\nYour Answer: ");
                userAnswer.set(sc.nextInt());
                answerGiven = true;
            } catch (Exception e) {}
        });

        inputThread.start();

        // Wait till answer or time up
        while (!answerGiven && !timeUp) {
            Thread.sleep(100);
        }

        timer.interrupt();
        System.out.println();

        // ==========================
        // TIME UP
        // ==========================
        if (timeUp && !answerGiven) {
            beep();
            System.out.println("⏳ TIME UP!");
            System.out.println("Correct Answer: " + correct);
            return;
        }

        // ==========================
        // USER ANSWER CHECK
        // ==========================
        if (userAnswer.get() == correct) {
            ding();
            System.out.println("✔ Correct Answer!");
            score++;
        } else {
            beep();
            System.out.println("❌ Wrong Answer!");
            System.out.println("Correct Answer: " + correct);
        }
    }


    static void beep() {
        System.out.print("\007");
        System.out.flush();
    }

    static void ding() {
        System.out.print("\007");
        System.out.flush();
    }

    static void loadingAnimation() throws Exception {
        System.out.print("Loading");
        for (int i = 0; i < 3; i++) {
            System.out.print(".");
            Thread.sleep(300);
        }
        System.out.println();
    }
}
