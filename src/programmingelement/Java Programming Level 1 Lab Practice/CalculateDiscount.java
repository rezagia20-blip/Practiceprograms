import java.util.*;

public class CalculateDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Student Fee:");
        double fee = sc.nextDouble();
        System.out.println("Enter the Discount Percentage:");
        double discountPercent = sc.nextDouble();
        double discountAmount = (fee * discountPercent) / 100;
        double discountedPrice = fee - discountAmount;
        System.out.println("The Original Fee is INR " + fee);
        System.out.println("The Discount Amount is INR " + discountAmount);
        System.out.println("The Final Fee to Pay is INR " + discountedPrice);
        sc.close();
    }
}