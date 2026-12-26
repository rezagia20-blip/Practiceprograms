import java.util.*;
public class Findvolume{
    public static void main(String[] args){
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter Radius Value");
    float Radius= sc.nextFloat();
    float height= sc.nextFloat();
    final float pi=3.14f;
    float Volume= (pi * Radius * Radius * height);
    System.out.println("volume of a cylinder:"+ Volume);
    sc.close();
    }
}