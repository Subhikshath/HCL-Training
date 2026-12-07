
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private List<StudentSpecific> students = new ArrayList<>();

    // Add student
    public void addStudent(StudentSpecific student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        if (findStudentById(student.getId()) != null) {
            throw new IllegalArgumentException("Duplicate student ID");
        }

        students.add(student);
        System.out.println("Student added successfully");
    }

    // Find student by ID
    public StudentSpecific findStudentById(int id) {

        for (StudentSpecific student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    // Display all students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found");
            return;
        }

        for (StudentSpecific student : students) {
            System.out.println(student);
        }
    }

    // Update student details
    public void updateStudent(int id, String name, int age,
                              String email, String department) {

        StudentSpecific student = findStudentById(id);

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        student.setName(name);
        student.setAge(age);
        student.setEmail(email);
        student.setDepartment(department);

        System.out.println("Student updated successfully");
    }

    // Delete student
    public void deleteStudent(int id) {

        StudentSpecific student = findStudentById(id);

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        students.remove(student);
        System.out.println("Student deleted successfully");
    }

    public static void main(String[] args) {

        StudentService service = new StudentService();

        StudentSpecific s1 = new StudentSpecific(
                101, "Arun", 21, "arun@gmail.com", "IT");

        StudentSpecific s2 = new StudentSpecific(
                102, "Bala", 22, "bala@gmail.com", "CSE");

        service.addStudent(s1);
        service.addStudent(s2);

        System.out.println("\nAll Students:");
        service.displayStudents();

        System.out.println("\nSearching Student:");
        System.out.println(service.findStudentById(101));

        System.out.println("\nUpdating Student:");
        service.updateStudent(
                101, "Arun Kumar", 22,
                "arunkumar@gmail.com", "IT");

        System.out.println("\nAfter Update:");
        service.displayStudents();

        System.out.println("\nDeleting Student:");
        service.deleteStudent(102);

        System.out.println("\nFinal Student List:");
        service.displayStudents();
    }
}
