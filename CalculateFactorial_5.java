
package Lec5_Loop;
import java.util.Scanner;
public class CalculateFactorial_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a non-negative integer N: ");
        int N = scanner.nextInt();

        if (N < 0) {
            System.out.println("Invalid input! N must be non-negative.");
        } else {
            long factorial = 1; 

            for (int i = N; i >= 1; i--) {
                factorial *= i;
            }

            System.out.println("The factorial of " + N + " is: " + factorial);
        }

        scanner.close();
    }
}


