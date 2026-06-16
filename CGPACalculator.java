import java.util.Scanner;

public class CGPACalculator {

    public double calculateGPA(Scanner sc) {

        System.out.print("Enter Number of Subjects: ");
        int subjects = sc.nextInt();

        double totalPoints = 0;
        int totalCredits = 0;

        for (int i = 1; i <= subjects; i++) {

            System.out.println("\nSubject " + i);

            System.out.print("Enter Credit: ");
            int credit = sc.nextInt();

            System.out.print("Enter Grade Point: ");
            int gradePoint = sc.nextInt();

            totalPoints += credit * gradePoint;
            totalCredits += credit;
        }

        return totalPoints / totalCredits;
    }
}