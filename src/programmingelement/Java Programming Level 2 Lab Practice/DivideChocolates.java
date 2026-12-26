import java.util.*;
public class DivideChocolates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of Chocolates:");
        int numberOfChocolates = sc.nextInt();
        System.out.println("Enter Number of Children:");
        int numberOfChildren = sc.nextInt();
        int chocolatesPerChild = numberOfChocolates / numberOfChildren;
        int remainingChocolates = numberOfChocolates % numberOfChildren;
        System.out.println("The number of chocolates each child gets is "+ chocolatesPerChild + " and the number of remaining chocolates are "+ remainingChocolates);
        sc.close();
    }
}