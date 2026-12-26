import java.util.Scanner;
public class FindOddEvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a natural number:");
        int number = sc.nextInt();
        while (number <= 0) {
            System.out.println("Invalid number. Enter a positive number:");
            number = sc.nextInt();
        }
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " is an even number");
            } else {
                System.out.println(i + " is an odd number");
            }
        }
        sc.close();
    }
}