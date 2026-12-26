//Write a program to check if a number is divisible by 5
import java.util.Scanner;
public class DivisibleByNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Number:");
        int givenNumber = sc.nextInt();
        if (givenNumber%5==0){
			System.out.println("Is the number "+givenNumber+" divisible by 5: 'YES'"); 
		}
        sc.close();
    }
}