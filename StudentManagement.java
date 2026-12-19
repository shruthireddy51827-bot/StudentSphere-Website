
import java.util.ArrayList;

public class StudentManagement {

    private ArrayList<Student> students;

    public StudentManagement() {
        students = new ArrayList<>();
    }

    // Add student
    public void addStudent(Student student) {
        if (searchStudent(student.getUsn()) != null) {
            System.out.println("USN already exists!");
            return;
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    // Search student
    public Student searchStudent(String usn) {
        for (Student student : students) {
            if (student.getUsn().equalsIgnoreCase(usn)) {
                return student;
            }
        }
        return null;
    }

    // Delete student
    public boolean deleteStudent(String usn) {
        Student student = searchStudent(usn);

        if (student != null) {
            students.remove(student);
            return true;
        }

        return false;
    }

    // Update student
    public boolean updateStudent(String usn, String name,
                                 String branch, int semester,
                                 String email, String phone) {

        Student student = searchStudent(usn);

        if (student != null) {
            student.setName(name);
            student.setBranch(branch);
            student.setSemester(semester);
            student.setEmail(email);
            student.setPhone(phone);
            return true;
        }

        return false;
    }

    // Get all students
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    // Total students
    public int getTotalStudents() {
        return students.size();
    }
}
