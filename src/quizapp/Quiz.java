package quizapp;

import java.io.*;
import java.util.*;

public class Quiz {
    private List<Questions> questions = new ArrayList<>();
    private int score = 0;

    public Quiz() {
        loadQuestions();
    }

    private void loadQuestions() {
        try (BufferedReader br = new BufferedReader(new FileReader("src/quizapp/resources/questions.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Skip empty or malformed lines
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split("\\|");
                if (parts.length < 6) {
                    System.out.println("⚠️ Skipping invalid line: " + line);
                    continue;
                }

                String question = parts[0];
                String[] options = Arrays.copyOfRange(parts, 1, 5);
                int answer = Integer.parseInt(parts[5].trim());

                questions.add(new Questions(question, options, answer));
            }
        } catch (IOException e) {
            System.out.println("❌ Error loading questions: " + e.getMessage());
        }
    }



    public void start() {
        Scanner scanner = new Scanner(System.in);

        for (Questions q : questions) {
            System.out.println("\n" + q.getQuestion());
            String[] options = q.getOptions();
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ". " + options[i]);
            }

            TimerThread timer = new TimerThread(10); // 10 sec per question
            timer.start();

            int answer = -1;
            if (scanner.hasNextInt()) {
                answer = scanner.nextInt();
            }

            if (!timer.isTimeUp() && answer == q.getAnswerIndex()) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct Answer: " + q.getOptions()[q.getAnswerIndex() - 1]);
            }
        }

        System.out.println("\n🎉 Quiz Over! Your Score: " + score + "/" + questions.size());
    }
}
