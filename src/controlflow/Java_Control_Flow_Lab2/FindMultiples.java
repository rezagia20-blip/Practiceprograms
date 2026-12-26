import java.util.Scanner;
public class FindMultiples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number below 100:");
        int number = sc.nextInt();
        if (number > 0 && number < 100) {
            for (int i = 100;i >= 1;i--){
                if (i % number == 0) {
                    System.out.println(i);
                    continue;
                }
            }
        } else {
            System.out.println("Not a positive integer below 100 is entered");
        }
        sc.close();
    }
}