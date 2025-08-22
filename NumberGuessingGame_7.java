
package Lec5_Loop;
import java.util.Scanner;
import java.util.Random;
public class NumberGuessingGame_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        
        int secretNumber = rand.nextInt(100) + 1;
        int guess = 0;
        
        System.out.println("I have chosen a number between 1 and 100.");
        System.out.println("Try to guess it!");

        while (guess != secretNumber) {
            System.out.print("Your guess: ");
            guess = scanner.nextInt();

            if (guess > secretNumber) {
                System.out.println("Your number is higher than the secret number.");
            } else if (guess < secretNumber) {
                System.out.println("Your number is lower than the secret number.");
            } else {
                System.out.println("🎉 Congratulations! You guessed correctly!");
            }
        }
        scanner.close();
    }
}


