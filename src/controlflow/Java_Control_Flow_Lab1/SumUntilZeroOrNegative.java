//Rewrite the program 10 to find the sum until the user enters 0 or a negative number using while loop and break statement
import java.util.Scanner;
public class SumUntilZeroOrNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0.0;
        while (true) {
            System.out.println("Enter a number:");
            double number = sc.nextDouble();
            if (number <= 0) {
                break;
            }
            total = total + number;
        }
        System.out.println("The total sum is " + total);
        sc.close();
    }
}