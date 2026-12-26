import java.util.*;
public class CalculateGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Physics Mark:");
        double physics = sc.nextDouble();
        System.out.println("Enter Chemistry Mark:");
        double chemistry = sc.nextDouble();
        System.out.println("Enter Maths Mark:");
        double maths = sc.nextDouble();
        double total = physics + chemistry + maths;
        double average = total / 3;
        double percentage = (total / 300) * 100;
        System.out.println("Total Mark: " + total);
        System.out.println("Average Mark: " + average);
        System.out.println("Percentage: " + percentage + "%");
        if (percentage >= 80) {
            System.out.println("Grade: A");
            System.out.println("Remarks: Level 4, above agency-normalized standards");
        }
        else if (percentage >= 70) {
            System.out.println("Grade: B");
            System.out.println("Remarks: Level 3, at agency-normalized standards");
        }
        else if (percentage >= 60) {
            System.out.println("Grade: C");
            System.out.println("Remarks: Level 2, below, but approaching agency-normalized standards");
        }
        else if (percentage >= 50) {
            System.out.println("Grade: D");
            System.out.println("Remarks: Level 1, well below agency-normalized standards");
        }
        else if (percentage >= 40) {
            System.out.println("Grade: E");
            System.out.println("Remarks: Level 1-, too below agency-normalized standards");
        }
        else {
            System.out.println("Grade: R");
            System.out.println("Remarks: Remedial standards");
        }

        sc.close();
    }
}