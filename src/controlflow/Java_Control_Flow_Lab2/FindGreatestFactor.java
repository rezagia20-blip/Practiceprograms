//Create a program to print the greatest factor of a number beside itself using a loop.
import java.util.Scanner;
public class FindGreatestFactor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int number = sc.nextInt();
        int greatestFactor = 1;
        if (number > 1) {
            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }
            System.out.println("Greatest factor: " + greatestFactor);
        } else {
            System.out.println("Enter a number greater than 1");
        }
        sc.close();
    }
}