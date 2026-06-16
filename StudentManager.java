import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void displayAllStudents() {
        System.out.println("\n===== ALL STUDENTS REPORT =====");

        for (Student s : students) {
            System.out.println("------------------------");
            s.displayStudentInfo();
        }
    }
}