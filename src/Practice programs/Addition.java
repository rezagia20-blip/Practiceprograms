import java.util.*;
public class Addition{
    public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter a First Number:");
    int FirstNumber = sc.nextInt();
    System.out.println("Enter a Second Number:");
    int SecondNumber = sc.nextInt();
    System.out.println("Additionof Two Numbers:"+ (FirstNumber + SecondNumber));
    sc.close();
    }
}