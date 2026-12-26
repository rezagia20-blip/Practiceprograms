import java.util.Scanner;
public class FindSideSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your perimeter value:");
        float perimeter = sc.nextFloat();
        float side = perimeter/4;
        System.out.println("The length of the side is "+side+" whose perimeter is "+perimeter);
        sc.close();
    }
}