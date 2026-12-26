import java.util.Scanner;
public class FindPowerWhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int number = sc.nextInt();
        System.out.println("Enter the power:");
        int power = sc.nextInt();
        long result = 1;
        int counter = 0;
        if (number > 0 && power > 0) {
            while (counter < power) {
                result = result * number;
                counter++;
            }
            System.out.println("The result is " + result);
        } else {
            System.out.println("Entered number is not positive");
        }
        sc.close();
    }
}