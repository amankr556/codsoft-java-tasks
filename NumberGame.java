  import java.util.*;

    public class NumberGame {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Random random = new Random();

            int lowerBound = 1, upperBound = 100;
            int target = random.nextInt(upperBound - lowerBound + 1) + lowerBound;
            int attempts = 0, maxAttempts = 7;
            boolean guessed = false;

            System.out.println("🎮 Welcome to the Number Guessing Game!");
            System.out.println("I have selected a number between " + lowerBound + " and " + upperBound + ".");
            System.out.println("You have " + maxAttempts + " attempts to guess it.\n");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == target) {
                    System.out.println("✅ Correct! You guessed the number in " + attempts + " attempts.");
                    guessed = true;
                    break;
                } else if (guess < target) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }
            }

            if (!guessed) {
                System.out.println("❌ Sorry, you've used all attempts. The number was: " + target);
            }

            sc.close();
        }
    }

