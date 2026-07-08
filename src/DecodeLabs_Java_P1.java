import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class DecodeLabs_Java_P1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        boolean playAgain = true;
        int totalScore = 0;
        int round = 1;

        System.out.println("======================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("======================================");

        while (playAgain) {

            int targetNumber = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean guessed = false;

            System.out.println("\n========== ROUND " + round + " ==========");
            System.out.println("Guess the number between 1 and 100");
            System.out.println("Maximum Attempts: " + maxAttempts);

            while (!guessed && attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");

                try {

                    int guess = sc.nextInt();
                    attempts++;

                    if (guess < 1 || guess > 100) {
                        System.out.println("Please enter a number between 1 and 100.");
                        continue;
                    }

                    if (guess == targetNumber) {

                        guessed = true;

                        int score = (maxAttempts - attempts + 1) * 10;
                        totalScore += score;

                        System.out.println("\nCongratulations!");
                        System.out.println("You guessed the correct number.");
                        System.out.println("Attempts Used : " + attempts);
                        System.out.println("Score Earned  : " + score);

                    } else if (guess < targetNumber) {

                        System.out.println("Too Low!");

                    } else {

                        System.out.println("Too High!");

                    }

                } catch (InputMismatchException e) {

                    System.out.println("Invalid Input! Please enter only numbers.");
                    sc.next();

                }

            }

            if (!guessed) {

                System.out.println("\nGame Over!");
                System.out.println("The correct number was: " + targetNumber);

            }

            System.out.println("\nTotal Score : " + totalScore);

            System.out.print("\nDo you want to play again? (Y/N): ");

            String choice = sc.next();

            if (!choice.equalsIgnoreCase("Y")) {
                playAgain = false;
            }

            round++;

        }

        System.out.println("\n======================================");
        System.out.println("        GAME FINISHED");
        System.out.println("======================================");
        System.out.println("Rounds Played : " + (round - 1));
        System.out.println("Final Score   : " + totalScore);
        System.out.println("Thank you for playing!");

        sc.close();
    }
}