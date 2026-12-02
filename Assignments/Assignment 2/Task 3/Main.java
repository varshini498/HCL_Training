import java.util.ArrayList;
import java.util.List;

public class Main {

    public static String calculateGrade(int marks) {

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                    "Marks must be between 0 and 100");
        }

        return switch (marks / 5) {
            case 18, 19, 20 -> "A";
            case 15, 16, 17 -> "B";
            case 12, 13, 14 -> "C";
            case 10, 11 -> "D";
            default -> "F";
        };
    }

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Arun", 85));
        students.add(new Student(102, "Priya", 45));
        students.add(new Student(103, "Divya", 92));
        students.add(new Student(104, "Karthik", 50));
        students.add(new Student(105, "Ram", 35));
        students.add(new Student(106, "Anu", 78));
        students.add(new Student(107, "Meena", 65));
        students.add(new Student(108, "Ravi", 49));
        students.add(new Student(109, "Kumar", 100));
        students.add(new Student(110, "Nila", 0));

        long passedCount = students.stream()
                .filter(s -> s.getMarks() >= 50)
                .count();

        int highestMark = students.stream()
                .mapToInt(Student::getMarks)
                .max()
                .orElse(0);

        double averageMark = students.stream()
                .mapToInt(Student::getMarks)
                .average()
                .orElse(0.0);

        String report = """
                ========================================
                   STUDENT PERFORMANCE REPORT
                ========================================
                Total Students  : %d
                Passed Students : %d
                Failed Students : %d
                Highest Mark    : %d
                Average Mark    : %.2f
                ========================================
                """.formatted(
                students.size(),
                passedCount,
                students.size() - passedCount,
                highestMark,
                averageMark
        );

        System.out.print(report);

        System.out.printf("%-6s %-12s %-8s %-6s%n",
                "ID", "Name", "Marks", "Grade");

        System.out.println("----------------------------------------");

        for (Student student : students) {

            System.out.printf("%-6d %-12s %-8d %-6s%n",
                    student.getStudentId(),
                    student.getName(),
                    student.getMarks(),
                    calculateGrade(student.getMarks()));
        }

        System.out.println("========================================");
    }
}