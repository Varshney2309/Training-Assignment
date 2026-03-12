package training_assignments;

import java.util.*;

public class PigDiceGame {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int turn = 1;

        System.out.println("Let's Play PIG!");

        //
        while (totalScore < 20) {

            int turnScore = 0;
            System.out.println("\nTURN " + turn);

            while (true) {

                System.out.print("Roll or hold? (r/h): ");
                String input = scanner.next().toLowerCase();

               
                if (!input.equals("r") && !input.equals("h")) {
                    System.out.println("Error: Invalid input! Please enter 'r' or 'h'.");
                    continue;
                }

                char choice = input.charAt(0);

                if (choice == 'r') {

                    int die = random.nextInt(6) + 1;
                    System.out.println("Die: " + die);

                    if (die == 1) {
                        turnScore = 0;
                        System.out.println("Turn over. No score.");
                        break;
                    }

                    turnScore += die;

                }
                else if (choice == 'h') {

                    totalScore += turnScore;

                    System.out.println("Score for turn: " + turnScore);
                    System.out.println("Total score: " + totalScore);

                    break;
                }
            }

            turn++;
        }

        System.out.println("\nYou finished in " + (turn - 1) + " turns!");
        System.out.println("Game over!");

        scanner.close();
    }
}

