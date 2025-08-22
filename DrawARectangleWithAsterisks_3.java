package Lec5_Loop;
import java.util.Scanner;
public class DrawARectangleWithAsterisks_3 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the height of the rectangle: ");
            int height = scanner.nextInt();

            System.out.print("Enter the width of the rectangle: ");
            int width = scanner.nextInt();
            for (int i = 0; i < height; i++) {
                for (int j = 0; j < width; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}
