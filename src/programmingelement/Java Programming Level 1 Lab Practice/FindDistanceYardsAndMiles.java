import java.util.Scanner;
public class FindDistanceYardsAndMiles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Distance value:");
        float distanceInFeet = sc.nextFloat();
        float distanceInYards= distanceInFeet/3;
		float distanceInmiles= distanceInYards/1760;
        System.out.println("The distance in feet is "+distanceInFeet+" and distance in yards is "+distanceInYards +" and distance in miles is "+ distanceInmiles);
        sc.close();
    }
}