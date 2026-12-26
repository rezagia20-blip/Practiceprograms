import java.util.*;
public class ConvertTemperature{
    public static void main(String[] args){
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter Temperature in Celius");
    float Celsius= sc.nextFloat();
    float Fahrenheit =((Celsius * 9/5) + 32);
    System.out.println("Temperature Of Fahrenheit"+ Fahrenheit);
    sc.close();
    }
}