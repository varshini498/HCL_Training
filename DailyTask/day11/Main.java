import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();

        System.out.println("Student service demonstration");

        List<String> skills = new ArrayList<>(Arrays.asList("Java", "SQL"));
        Student student = new Student(
                1001, "Asha Kumar", "asha@example.com", "Computer Science", 8.6, skills);
        skills.add("Python");
        check(student.getSkills().equals(Arrays.asList("Java", "SQL")),
                "Student constructor defensively copies skills");

        service.registerStudent(student);
        check(service.searchStudentById(1001) != null, "Student registration and search");
        check(service.searchStudentById(9999) == null, "Search for missing student");
        System.out.println("Found: " + service.searchStudentById(1001));

        Student duplicateIdStudent = new Student(
                1001, "Another Student", "another@example.com", "Mathematics", 7.5, null);
        expectIllegalArgument(
                () -> service.registerStudent(duplicateIdStudent),
                "Duplicate student ID is rejected");

        List<Student> allStudents = service.getAllStudents();
        check(allStudents.size() == 1, "Retrieve all registered students");
        allStudents.clear();
        check(service.getAllStudents().size() == 1,
                "Changing the returned student list does not change the service");

        Student returnedStudent = service.searchStudentById(1001);
        returnedStudent.setName("Changed Outside Service");
        check("Asha Kumar".equals(service.searchStudentById(1001).getName()),
                "Changing a returned student does not change the service");

        Student updatedStudent = new Student(
                1001, "Asha Kumar", "asha.kumar@example.com",
                "Software Engineering", 9.1, Arrays.asList("Java", "SQL", "Python"));
        check(service.updateStudent(1001, updatedStudent), "Update registered student");
        check("Software Engineering".equals(
                        service.searchStudentById(1001).getDepartment()),
                "Updated student details are stored");

        Student sameIdStudent = new Student(
                1001, "Different Details", "different@example.com", "Other", 6.0, null);
        check(updatedStudent.equals(sameIdStudent),
                "Students with the same ID are equal");
        check(updatedStudent.hashCode() == sameIdStudent.hashCode(),
                "Equal students have the same hash code");

        expectIllegalArgument(
                () -> new Student(0, "Invalid ID", "valid@example.com", "IT", 5.0, null),
                "Invalid student ID is rejected");
        expectIllegalArgument(
                () -> new Student(1002, " ", "valid@example.com", "IT", 5.0, null),
                "Blank name is rejected");
        expectIllegalArgument(
                () -> new Student(1002, "Valid Name", "not-an-email", "IT", 5.0, null),
                "Invalid email is rejected");
        expectIllegalArgument(
                () -> new Student(1002, "Valid Name", "valid@example.com", "IT", 10.1, null),
                "Out-of-range CGPA is rejected");
        expectIllegalArgument(
                () -> service.registerStudent(null),
                "Null student registration is rejected");
        expectIllegalArgument(
                () -> service.updateStudent(1001, null),
                "Null student update is rejected");

        Student studentWithNullSkills = new Student(
                1002, "No Skills Yet", "skills@example.com", null, 0.0, null);
        check(studentWithNullSkills.getSkills().isEmpty(),
                "Null skills are treated as an empty list");
        service.registerStudent(studentWithNullSkills);
        check(service.getAllStudents().size() == 2, "Register a second student");

        check(service.deleteStudent(1002), "Delete registered student");
        check(!service.deleteStudent(1002), "Deleting a missing student returns false");
        check(service.getAllStudents().size() == 1, "Only the remaining student is registered");

        System.out.println("Existing demonstration checks completed.");

        System.out.println("\nREGRESSION TESTS");
        expectRuntimeException(
                () -> service.searchStudentById(-1),
                IllegalArgumentException.class,
                "Searching with a negative student ID is rejected");
        expectRuntimeException(
                () -> service.deleteStudent(0),
                IllegalArgumentException.class,
                "Deleting with a zero student ID is rejected");
        expectRuntimeException(
                () -> service.updateStudent(0, updatedStudent),
                IllegalArgumentException.class,
                "Updating with an invalid target student ID is rejected");
        expectRuntimeException(
                () -> student.setStudentId(1003),
                IllegalStateException.class,
                "Changing an initialized student ID is rejected");
        checkRegression(!new Student().equals(new Student()),
                "Distinct uninitialized students are not equal");
        expectRuntimeException(
                () -> service.registerStudent(new Student()),
                IllegalArgumentException.class,
                "Registering an uninitialized student is rejected");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError("FAIL: " + description);
        }
        System.out.println("PASS: " + description);
    }

    private static void expectIllegalArgument(Runnable action, String description) {
        try {
            action.run();
        } catch (IllegalArgumentException exception) {
            System.out.println("PASS: " + description);
            return;
        }
        throw new AssertionError("FAIL: " + description);
    }

    private static void expectRuntimeException(
            Runnable action, Class<? extends RuntimeException> expectedException,
            String description) {
        try {
            action.run();
            System.out.println("FAIL: " + description
                    + " (no exception was thrown)");
        } catch (RuntimeException exception) {
            if (expectedException.isInstance(exception)) {
                System.out.println("PASS: " + description);
            } else {
                System.out.println("FAIL: " + description + " (threw "
                        + exception.getClass().getSimpleName() + ")");
            }
        }
    }

    private static void checkRegression(boolean condition, String description) {
        System.out.println((condition ? "PASS: " : "FAIL: ") + description);
    }
}