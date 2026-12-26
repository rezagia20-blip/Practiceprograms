import java.util.*;
public class TemperaturConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Temperature in Celsius:");
        double celsius = sc.nextDouble();
        double farenheitResult = (celsius * 9 / 5) + 32;
        System.out.println("The " + celsius + " celsius is "+ farenheitResult + " fahrenheit");
        sc.close();
    }
}