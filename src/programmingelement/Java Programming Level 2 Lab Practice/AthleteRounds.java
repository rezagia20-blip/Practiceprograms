import java.util.*;
public class AthleteRounds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First Side in Meters:");
        double side1 = sc.nextDouble();
        System.out.println("Enter Second Side in Meters:");
        double side2 = sc.nextDouble();
        System.out.println("Enter Third Side in Meters:");
        double side3 = sc.nextDouble();
        double perimeter = side1 + side2 + side3;
        double distance = 5000;
        double rounds = distance / perimeter;
        System.out.println("The total number of rounds the athlete will run is "+ rounds + " to complete 5 km");
        sc.close();
    }
}