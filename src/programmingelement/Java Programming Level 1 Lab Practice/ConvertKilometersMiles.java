//convert distance in kilometers to miles.
import java.util.*;
public class ConvertKilometersMiles {
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the km:");
		int km = sc.nextInt();
		double  miles= 1.6 * (double)km;
		System.out.println("The total miles is :"+ miles+" mile for the given:"+ km+" km");
	}
}