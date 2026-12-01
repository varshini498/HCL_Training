import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a student and their academic information.
 */
public class Student {

    private int studentId;
    private String name;
    private String email;
    private String department;
    private double cgpa;
    private List<String> skills;

    public Student() {
        this.skills = new ArrayList<>();
    }

    public Student(int studentId, String name,
                   String email, String department,
                   double cgpa, List<String> skills) {

        setStudentId(studentId);
        setName(name);
        setEmail(email);
        setDepartment(department);
        setCgpa(cgpa);
        setSkills(skills);
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {

        if (studentId <= 0) {
            throw new IllegalArgumentException(
                    "Student ID must be positive.");
        }

        // Prevent changes to an initialized identity.
        if (this.studentId != 0 &&
                this.studentId != studentId) {
            throw new IllegalStateException(
                    "Student ID cannot be changed.");
        }

        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Name must not be null or blank.");
        }

        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {

        if (email == null || email.trim().isEmpty()
                || !email.matches(
                "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            throw new IllegalArgumentException(
                    "Email must be a valid address.");
        }

        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {

        if (!Double.isFinite(cgpa)
                || cgpa < 0.0 || cgpa > 10.0) {

            throw new IllegalArgumentException(
                    "CGPA must be between 0.0 and 10.0.");
        }

        this.cgpa = cgpa;
    }

    public List<String> getSkills() {
        return new ArrayList<>(skills);
    }

    public void setSkills(List<String> skills) {

        List<String> copiedSkills = skills == null
                ? new ArrayList<>()
                : new ArrayList<>(skills);

        if (copiedSkills.contains(null)) {
            throw new IllegalArgumentException(
                    "Skills must not contain null values.");
        }

        this.skills = copiedSkills;
    }

    @Override
    public boolean equals(Object object) {

        if (this == object) {
            return true;
        }

        if (!(object instanceof Student)) {
            return false;
        }

        Student student = (Student) object;

        // Uninitialized students are not logically equal.
        return studentId > 0
                && studentId == student.studentId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", department='" + department + '\'' +
                ", cgpa=" + cgpa +
                ", skills=" + skills +
                '}';
    }
}