import java.util.Scanner;
public class FindPower{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int number = sc.nextInt();
        System.out.println("Enter the power:");
        int power = sc.nextInt();
        long result = 1;
        if (number > 0 && power > 0) {
            for (int i = 1; i <= power; i++) {
                result = result * number;
            }
            System.out.println("The power of " + number +" raised to " + power + " is " + result);
        } else {
            System.out.println("Please enter positive integers");
        }
        sc.close();
    }
}