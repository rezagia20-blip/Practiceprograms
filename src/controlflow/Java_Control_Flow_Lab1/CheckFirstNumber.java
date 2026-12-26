//Write a program to check if the first is the smallest of the 3 numbers.
import java.util.Scanner;
public class CheckFirstNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Number:");
        int firstNumber = sc.nextInt();
		System.out.println("Enter your Number:");
        int secondNumber = sc.nextInt();
		System.out.println("Enter your Number:");
        int thirdNumber = sc.nextInt();
        if (firstNumber < secondNumber && firstNumber < thirdNumber){
			System.out.println("The first number is the smallest"); 
		}
		else{
			System.out.println("The first number is not the smallest"); 
		}
        sc.close();
    }
}