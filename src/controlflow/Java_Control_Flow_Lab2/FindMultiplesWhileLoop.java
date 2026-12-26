import java.util.Scanner;
public class FindMultiplesWhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int number = sc.nextInt();
        if (number > 0 && number < 100) {
            int counter = 99;
            while (counter >= 1) {
                if (counter % number == 0) {
                    System.out.println(counter);
                    counter--;
                    continue;
                }
                counter--;
            }
        } else if (number <= 0) {
            System.out.println("Entered number is not positive");
        } else {
            System.out.println("Entered number is not below 100");
        }
        sc.close();
    }
}