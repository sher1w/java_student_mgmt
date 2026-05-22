import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Add a new student
    public void addStudent(Student s) {
        // Check for duplicate ID
        for (Student existing : students) {
            if (existing.getId() == s.getId()) {
                System.out.println("Error: Student with ID " + s.getId() + " already exists.");
                return;
            }
        }
        students.add(s);
        System.out.println("Student added successfully!");
    }

    // View all students
    public void viewAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n+----+----------------------+------+");
        System.out.println("| ID | Name                 | CGPA |");
        System.out.println("+----+----------------------+------+");
        for (Student s : students) {
            System.out.printf("| %-2d | %-20s | %-4.2f |\n", s.getId(), s.getName(), s.getCgpa());
        }
        System.out.println("+----+----------------------+------+");
        System.out.println("Total students: " + students.size());
    }

    // Search student by ID
    public Student searchById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    // Delete student by ID
    public void deleteById(int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) {
            System.out.println("Student with ID " + id + " deleted successfully.");
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    // Get total number of students
    public int getTotalStudents() {
        return students.size();
    }
}
