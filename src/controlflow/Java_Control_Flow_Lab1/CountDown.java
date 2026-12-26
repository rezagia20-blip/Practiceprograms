//Write a program to count down the number from the user input value to 1 using a while loop for a rocket launch
import java.util.*;
public class  CountDown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number for countdown");
		int countDown = sc.nextInt();
		int i=0;
		System.out.println("CountDown Starts now");
		while (countDown>i){
			System.out.println(countDown);
			countDown --;
		}
        sc.close();
    }
}