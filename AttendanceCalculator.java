import java.util.Scanner;

public class AttendanceCalculator {

    public void calculateAttendance(Scanner sc) {

        System.out.print("\nEnter Total Classes Conducted: ");
        int totalClasses = sc.nextInt();

        System.out.print("Enter Classes Attended: ");
        int attendedClasses = sc.nextInt();

        double attendance = ((double) attendedClasses / totalClasses) * 100;

        System.out.printf("Attendance Percentage: %.2f%%\n",
                attendance);

        if (attendance >= 75) {
            System.out.println("Status: Eligible for Exam");
        } else {
            System.out.println("Status: Attendance Shortage");
        }

    }
}