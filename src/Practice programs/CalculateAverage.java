import java.util.*;
public class CalculateAverage{
	public static void main(String[] args){
	Scanner sc =new Scanner(System.in);
	System.out.println("Enter First Number Value:");
	int First_Number= sc.nextInt();
	System.out.println("Enter Second Number Value:");
	int Second_Number= sc.nextInt();
	System.out.println("Enter Third Number Value:");
	int Third_Number= sc.nextInt();
	int Average= ((First_Number+Second_Number+Third_Number)/3);
	System.out.println("Average Value of three input:"+ Average);
	sc.close();
	
	}
}