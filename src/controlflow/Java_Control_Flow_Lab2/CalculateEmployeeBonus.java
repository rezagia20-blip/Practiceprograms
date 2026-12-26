import java.util.Scanner;
public class CalculateEmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the employee salary:");
        double salary = sc.nextDouble();
        System.out.println("Enter the years of service:");
        int yearsOfService = sc.nextInt();
        double bonus = 0.0;
        if (yearsOfService > 5) {
            bonus = (salary * 5) / 100;
            System.out.println("The employee bonus is INR " + bonus);
        } else {
            System.out.println("The employee is not eligible for a bonus");
        }
        sc.close();
    }
}