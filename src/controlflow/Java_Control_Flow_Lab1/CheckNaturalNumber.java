//Write a program to check for the natural number and write the sum of n natural numbers 
import java.util.Scanner;
public class CheckNaturalNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Number:");
        int Number = sc.nextInt();
        if (Number>0){
			int sumNaturalNum=Number * (Number+1) / 2;
			System.out.println("The sum of "+Number+" natural numbers is "+sumNaturalNum);			
		}
		else{
			System.out.println("The number "+Number+" is not a natural number");
		}
        sc.close();
    }
}