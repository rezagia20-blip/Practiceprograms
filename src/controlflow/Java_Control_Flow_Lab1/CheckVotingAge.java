//Write a program to check whether a person can vote, depending on whether his/her age is greater than or equal to 18.
import java.util.*;
public class CheckVotingAge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Age:");
        int age = sc.nextInt();
        if (age>18){
			System.out.println("The person can vote");			
		}
		else{
			System.out.println("The person cannot vote");
		}
        sc.close();
    }
}