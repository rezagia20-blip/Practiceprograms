import java.util.*;
public class LeapYearSingle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Year Above 1582");
        int year = sc.nextInt();
        if (year >= 1582 && year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {
            System.out.println("Leap Year");
        }
        else {
            System.out.println("Not a Leap Year or Invalid Year");
        }
        sc.close();
    }
}