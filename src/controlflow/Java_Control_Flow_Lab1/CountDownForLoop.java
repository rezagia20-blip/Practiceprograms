//Write a program to count down the number from the user input value to 1 using a while loop for a rocket launch
import java.util.*;
public class  CountDownForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number for countdown");
		for(int countDown = sc.nextInt(); countDown >0; countDown--){
			System.out.println(countDown);
		}
        sc.close();
    }
}