import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StudentService {
    private final Map<Integer, Student> students;

    public StudentService() {
        this.students = new LinkedHashMap<>();
    }

    
    public void registerStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student must not be null.");
        }

        int studentId = student.getStudentId();
        if (students.containsKey(studentId)) {
            throw new IllegalArgumentException(
                    "A student with ID " + studentId + " is already registered.");
        }

        students.put(studentId, copyStudent(student));
    }

    public Student searchStudentById(int studentId) {

    validateStudentId(studentId);

    Student student = students.get(studentId);

    return student == null ? null : copyStudent(student);
}

    public List<Student> getAllStudents() {
        List<Student> result = new ArrayList<>();
        for (Student student : students.values()) {
            result.add(copyStudent(student));
        }
        return result;
    }

    
    public boolean updateStudent(int studentId, Student updatedStudent) {
        if (updatedStudent == null) {
            throw new IllegalArgumentException("Updated student must not be null.");
        }
        if (updatedStudent.getStudentId() != studentId) {
            throw new IllegalArgumentException(
                    "Updated student ID must match the ID being updated.");
        }
        if (!students.containsKey(studentId)) {
            return false;
        }

        students.put(studentId, copyStudent(updatedStudent));
        return true;
    }

    public boolean deleteStudent(int studentId) {

    validateStudentId(studentId);

    return students.remove(studentId) != null;
}

    private Student copyStudent(Student student) {
        return new Student(
                student.getStudentId(),
                student.getName(),
                student.getEmail(),
                student.getDepartment(),
                student.getCgpa(),
                student.getSkills());
    }
    private void validateStudentId(int studentId) {
    if (studentId <= 0) {
        throw new IllegalArgumentException(
                "Student ID must be positive.");
    }
}
}