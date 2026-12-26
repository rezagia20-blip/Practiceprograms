import java.util.Scanner;
public class BasicCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your First Number:");
        float firstNum = sc.nextFloat();
        System.out.println("Enter your Second Number:");
        float secondNum = sc.nextFloat();
        System.out.println("The addition, subtraction, multiplication and division value of 2 numbers "+firstNum+" and "+secondNum+" is "+(firstNum+secondNum)+", "+(firstNum-secondNum)+", "+(firstNum*secondNum)+", and "+(firstNum/secondNum));
        sc.close();
    }
}