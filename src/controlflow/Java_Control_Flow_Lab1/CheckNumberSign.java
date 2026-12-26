// Write a program to check whether a number is positive, negative, or zero.
import java.util.*;
public class CheckNumberSign {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int n = sc.nextInt();
		if (n==0){
			System.out.println("Zero");
		}
		else if (n>0){
			System.out.println("positive");
		}
		else{
			System.out.println("negative");
		}
        sc.close();
    }
}