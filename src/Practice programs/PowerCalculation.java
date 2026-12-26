import java.util.*;
public class PowerCalculation{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Base Value");
		double base=sc.nextFloat();
		System.out.println("Enter Exponent Value");
		double exponent=sc.nextFloat();
		double result=Math.pow(base,exponent);
		System.out.println("Power of base and exponent:" + result);
		sc.close();
	}
}