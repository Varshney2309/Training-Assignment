package training_assignments;

import java.util.*;

public class NumberGuesser {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        String play = "yes";

        while (play.equalsIgnoreCase("yes")) {

            int randomNumber = rand.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 5;

            while (attempts < maxAttempts) {

                System.out.print("Guess a number (1-100): ");

                // validation for integer input
                if (!sc.hasNextInt()) {
                    System.out.println("Error: Please enter integers only.");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();

                // range validation
                if (guess < 1 || guess > 100) {
                    System.out.println("Error: Number must be between 1 and 100.");
                    continue;
                }

                attempts++;

                if (guess < randomNumber) {
                    System.out.println("Sorry too low");
                }
                else if (guess > randomNumber) {
                    System.out.println("Sorry too high");
                }
                else {
                    System.out.println("You won in attempt: " + attempts);
                    break;
                }
            }

            if (attempts == maxAttempts) {
                System.out.println("Maximum possible attempts -> " + maxAttempts);
                System.out.println("Game Over! Number was: " + randomNumber);
            }

            System.out.print("\nDo you want to play again (yes/no): ");
            play = sc.next();
        }

        System.out.println("Thanks for playing!");
        sc.close();
    }
}