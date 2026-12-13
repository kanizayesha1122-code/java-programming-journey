
import java.util.Scanner;

public class MarksAverage {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter marks for Subject 1: ");
        double subject1 = input.nextDouble();

        System.out.print("Enter marks for Subject 2: ");
        double subject2 = input.nextDouble();

        System.out.print("Enter marks for Subject 3: ");
        double subject3 = input.nextDouble();

        System.out.print("Enter marks for Subject 4: ");
        double subject4 = input.nextDouble();

        System.out.print("Enter marks for Subject 5: ");
        double subject5 = input.nextDouble();

        double total = subject1 + subject2 + subject3 + subject4 + subject5;

        double average = total / 5;

        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);

        input.close();
    }
}
