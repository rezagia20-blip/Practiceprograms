// Write a program SpringSeason that takes two int values month and day from the command line and prints “Its a Spring Season” otherwise prints “Not a Spring Season”. 
import java.util.*;
public class SpringSeason {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Month and Day:");
        String month = sc.next().toLowerCase();
		int day = sc.nextInt();
		
		if ((month.equals("march") && day >= 20 && day <= 31) ||
            (month.equals("april") && day >= 1 && day <= 30) ||
            (month.equals("may") && day >= 1 && day <= 31) ||
            (month.equals("june") && day >= 1 && day <= 20)){
			System.out.println("Its a Spring Season");
		}
		else{
			System.out.println("Not a Spring Season");
		}
        sc.close();
    }
}