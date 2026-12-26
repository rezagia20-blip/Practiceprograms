import java.util.Scanner;
public class FindYoungestAndTallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Amar's age:");
        int amarAge = sc.nextInt();
        System.out.println("Enter Akbar's age:");
        int akbarAge = sc.nextInt();
        System.out.println("Enter Anthony's age:");
        int anthonyAge = sc.nextInt();
        System.out.println("Enter Amar's height:");
        double amarHeight = sc.nextDouble();
        System.out.println("Enter Akbar's height");
        double akbarHeight = sc.nextDouble();
        System.out.println("Enter Anthony's height:");
        double anthonyHeight = sc.nextDouble();
        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            System.out.println("Amar is the youngest friend");
        } else if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            System.out.println("Akbar is the youngest friend");
        } else {
            System.out.println("Anthony is the youngest friend");
        }
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            System.out.println("Amar is the tallest friend");
        } else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            System.out.println("Akbar is the tallest friend");
        } else {
            System.out.println("Anthony is the tallest friend");
        }
        sc.close();
    }
}