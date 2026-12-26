import java.util.*;
public class CalculateSimpleInterest{
    public static void main(String[] args){
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter Principal Value:");
    float Principal= sc.nextFloat();
    System.out.println("Enter Rate Value:");
    float Rate= sc.nextFloat();
    System.out.println("Enter Time Value:");
    float Time=sc.nextFloat();
    float SimpleInterest= ((Principal * Rate * Time) / 100);
    System.out.println("Simple Interest:"+ SimpleInterest);
    sc.close();
    }
}