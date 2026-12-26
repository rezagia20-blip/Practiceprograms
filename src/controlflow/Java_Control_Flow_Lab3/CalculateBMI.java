import java.util.*;
public class CalculateBMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Weight in kg:");
        double weight = sc.nextDouble();
        System.out.println("Enter Height in cm:");
        double height = sc.nextDouble();
        height = height / 100;
        double bmi = weight / (height * height);
        System.out.printf("BMI: %.2f%n", bmi);
        if (bmi < 18.5) {
            System.out.println("Status: Underweight");
        }
        else if (bmi < 25) {
            System.out.println("Status: Normal");
        }
        else if (bmi < 40) {
            System.out.println("Status: Overweight");
        }
        else {
            System.out.println("Status: Obese");
        }
        sc.close();
    }
}