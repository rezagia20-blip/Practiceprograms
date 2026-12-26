import java.util.*;
public class FindArea{
    public static void main(String[] args){
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter Radius Value");
    float Radius= sc.nextFloat();
    final float pi=3.14f;
    float Area= (pi * Radius * Radius);
    System.out.println("Area of a circle:"+ Area);
    sc.close();
   }
}