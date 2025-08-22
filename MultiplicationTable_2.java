
package Lec5_Loop;
import java.util.Scanner;
public class MultiplicationTable_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer from 2 to 9: ");
        int n = scanner.nextInt();
        if (n < 2 || n > 9) {
            System.out.println("Invalid input! Please enter a number between 2 and 9.");
        } else {
            for (int i = 1; i <= 10; i++) {
                System.out.println(n + " x " + i + " = " + (n * i));
            }
        }
        scanner.close();
    }
}


