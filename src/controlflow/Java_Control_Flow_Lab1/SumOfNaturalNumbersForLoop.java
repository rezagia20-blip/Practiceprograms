import java.util.Scanner;
public class SumOfNaturalNumbersForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a natural number:");
        int n = sc.nextInt();
        if (n > 0) {
            long formulaSum = (long) n * (n + 1L) / 2;
            long loopSum = 0;
            for (long i = 1; i <= n; i++) {
                loopSum = loopSum + i;
            }
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + loopSum);
            if (formulaSum == loopSum) {
                System.out.println("Both computations are correct");
            } else {
                System.out.println("Both computations are different");
            }
        } else {
            System.out.println("It is not a natural number");
        }

        sc.close();
    }
}