import java.util.Scanner;

public class Main {

    public static int getGradePoint(String grade) {

        switch (grade.toUpperCase()) {
            case "O":
                return 10;
            case "A+":
                return 9;
            case "A":
                return 8;
            case "B+":
                return 7;
            case "B":
                return 6;
            case "C":
                return 5;
            default:
                return 0;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT ACADEMIC PERFORMANCE TRACKER =====");

        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter Register Number: ");
        String regNo = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Semester: ");
        int semester = sc.nextInt();
        sc.nextLine();

        Student student = new Student(
                studentName,
                regNo,
                department,
                semester);

        student.displayStudentInfo();

        AttendanceCalculator attendance = new AttendanceCalculator();

        attendance.calculateAttendance(sc);

        GradePredictor predictor = new GradePredictor();

        predictor.predictGrade(sc);

        System.out.print("Enter Number of Subjects: ");
        int n = sc.nextInt();
        sc.nextLine();
        Subject[] subjects = new Subject[n];

        double totalPoints = 0;
        int totalCredits = 0;

        for (int i = 0; i < n; i++) {

            System.out.println("\nSubject " + (i + 1));

            System.out.print("Enter Subject Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Credit: ");
            int credit = sc.nextInt();

            String grade;

            while (true) {

                System.out.print("Enter Grade (O, A+, A, B+, B, C): ");
                grade = sc.next();

                if (grade.equalsIgnoreCase("O") ||
                        grade.equalsIgnoreCase("A+") ||
                        grade.equalsIgnoreCase("A") ||
                        grade.equalsIgnoreCase("B+") ||
                        grade.equalsIgnoreCase("B") ||
                        grade.equalsIgnoreCase("C")) {

                    break;
                }

                System.out.println("Invalid Grade! Please enter a valid grade.");
            }

            sc.nextLine();

            subjects[i] = new Subject(name, credit, grade);

            int gradePoint = getGradePoint(grade);

            totalPoints += credit * gradePoint;
            totalCredits += credit;
        }

        double gpa = totalPoints / totalCredits;

        student.setGpa(gpa);

        FileManager fileManager = new FileManager();
        fileManager.saveReport(student, gpa);

        System.out.println("\n==================================");
        System.out.println("        SUBJECT REPORT");
        System.out.println("==================================");

        System.out.printf("%-20s %-10s %-10s\n",
                "Subject", "Credit", "Grade");

        for (Subject s : subjects) {
            System.out.printf("%-20s %-10d %-10s\n",
                    s.name, s.credit, s.grade);
        }

        System.out.println("==================================");
        System.out.printf("GPA : %.2f\n", student.getGpa());

        sc.close();

        if (gpa >= 9)
            System.out.println("Performance : Outstanding");
        else if (gpa >= 8)
            System.out.println("Performance : Excellent");
        else if (gpa >= 7)
            System.out.println("Performance : Very Good");
        else if (gpa >= 6)
            System.out.println("Performance : Good");
        else
            System.out.println("Performance : Needs Improvement");
    }
}