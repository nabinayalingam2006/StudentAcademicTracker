import java.util.Scanner;

public class GradePredictor {

    public void predictGrade(Scanner sc) {

        System.out.print("\nEnter Current GPA: ");
        double currentGPA = sc.nextDouble();

        System.out.print("Enter Target GPA: ");
        double targetGPA = sc.nextDouble();

        if (targetGPA <= currentGPA) {
            System.out.println("Target GPA already achieved!");
        } else {
            double required = targetGPA - currentGPA;

            System.out.printf(
                    "You need to improve by %.2f GPA points.\n",
                    required);

            System.out.println(
                    "Aim for more A+ and O grades.");
        }
    }
}