import java.util.*;
public class Calculateperimeter{
	public static void main(String[] args){
	Scanner sc =new Scanner(System.in);
	System.out.println("Enter length Value:");
	float length= sc.nextFloat();
	System.out.println("Enter width Value:");
	float width= sc.nextFloat();
	float Perimeter= (2 * (length + width));
	System.out.println("Perimeter of a rectangle:"+ Perimeter);
	sc.close();
	
	}
}