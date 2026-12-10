
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException(
                "Student cannot be null");
        }

        if (findStudentById(student.getStudentId()).isPresent()) {
            throw new IllegalArgumentException(
                "Student ID already exists");
        }

        students.add(student);
    }

    public List<Student> getAllStudents() {
        return List.copyOf(students);
    }

    public static void printHeader() {

        System.out.printf(
            "%-6s %-15s %-10s %-5s %6s %6s %6s %8s %8s%n",
            "ID", "Name", "Dept", "Sem",
            "Sub1", "Sub2", "Sub3", "Total", "Percent"
        );

        System.out.println("-".repeat(85));
    }

    public void displayAllStudents() {

        printHeader();

        students.forEach(System.out::println);
    }

    public List<Student> filterHighPerformers() {

        Predicate<Student> above75 =
            student -> student.getPercentage() > 75;

        return students.stream()
                .filter(above75)
                .toList();
    }

    public double calculateAverageMarks() {

        return students.stream()
                .mapToDouble(Student::getAverageMarks)
                .average()
                .orElse(0.0);
    }

    public Optional<Student> findTopper() {

        return students.stream()
                .max(Comparator.comparingDouble(
                    Student::getTotalMarks));
    }

    public Map<String, List<Student>> groupByDepartment() {

        return students.stream()
                .collect(Collectors.groupingBy(
                    Student::getDepartment));
    }

    public List<Student> sortByTotalMarks() {

        return students.stream()
                .sorted(Comparator.comparingDouble(
                    Student::getTotalMarks).reversed())
                .toList();
    }

    public Optional<Student> findStudentById(int studentId) {

        return students.stream()
                .filter(student ->
                    student.getStudentId() == studentId)
                .findFirst();
    }

    public Map<String, Double> getDepartmentAverage() {

        return students.stream()
                .collect(Collectors.groupingBy(
                    Student::getDepartment,
                    Collectors.averagingDouble(
                        Student::getAverageMarks)
                ));
    }

    public Map<String, Long> getDepartmentCount() {

        return students.stream()
                .collect(Collectors.groupingBy(
                    Student::getDepartment,
                    Collectors.counting()
                ));
    }
    
    public List<Student> getTopThreeStudents() {

        return students.stream()
                .sorted(Comparator.comparingDouble(
                    Student::getTotalMarks).reversed())
                .limit(3)
                .toList();
    }
}
