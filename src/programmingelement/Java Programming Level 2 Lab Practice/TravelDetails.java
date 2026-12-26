import java.util.*;
public class TravelDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Name:");
        String name = sc.nextLine();
        System.out.println("Enter Starting City:");
        String fromCity = sc.nextLine();
        System.out.println("Enter Via City:");
        String viaCity = sc.nextLine();
        System.out.println("Enter Destination City:");
        String toCity = sc.nextLine();
        System.out.println("Enter Distance from Starting City to Via City in Miles:");
        double fromToVia = sc.nextDouble();
        System.out.println("Enter Distance from Via City to Destination in Miles:");
        double viaToFinalCity = sc.nextDouble();
        System.out.println("Enter Time Taken from Starting City to Via City in Hours:");
        double fromToViaTime = sc.nextDouble();
        System.out.println("Enter Time Taken from Via City to Destination in Hours:");
        double viaToFinalCityTime = sc.nextDouble();
        double totalDistance = fromToVia + viaToFinalCity;
        double totalTime = fromToViaTime + viaToFinalCityTime;
        System.out.println(name + " travelled from " + fromCity+ " to " + toCity + " via " + viaCity);
        System.out.println("Total Distance: " + totalDistance + " Miles");
        System.out.println("Total Time Taken: " + totalTime + " Hours");
        sc.close();
    }
}