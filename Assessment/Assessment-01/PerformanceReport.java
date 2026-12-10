
import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class PerformanceReport {

    private final StudentService studentService;

    public PerformanceReport(StudentService studentService) {
        this.studentService = studentService;
    }

    public String generateReport(List<Student> students) {

        StringBuilder report = new StringBuilder();

        report.append("\n");
        report.append("=".repeat(85)).append("\n");
        report.append("       DEPARTMENT-WISE STUDENT PERFORMANCE REPORT\n");
        report.append("=".repeat(85)).append("\n");

        Map<String, List<Student>> departments =
            students.stream()
                .collect(Collectors.groupingBy(
                    Student::getDepartment,
                    TreeMap::new,
                    Collectors.toList()
                ));

        departments.forEach((department, studentList) -> {

            double average = studentList.stream()
                .mapToDouble(Student::getAverageMarks)
                .average()
                .orElse(0.0);

            long highPerformers = studentList.stream()
                .filter(student ->
                    student.getPercentage() > 75)
                .count();

            String topper = studentList.stream()
                .max(Comparator.comparingDouble(
                    Student::getTotalMarks))
                .map(Student::getStudentName)
                .orElse("Not available");

            report.append("\nDepartment: ")
                  .append(department).append("\n");

            report.append("-".repeat(45)).append("\n");

            report.append("Total Students     : ")
                  .append(studentList.size()).append("\n");

            report.append(String.format(
                "Average Marks      : %.2f%n", average));

            report.append("Students Above 75% : ")
                  .append(highPerformers).append("\n");

            report.append("Department Topper  : ")
                  .append(topper).append("\n");
        });

        double overallAverage = students.stream()
            .mapToDouble(Student::getAverageMarks)
            .average()
            .orElse(0.0);

        long overallHighPerformers = students.stream()
            .filter(student -> student.getPercentage() > 75)
            .count();

        report.append("\n").append("=".repeat(85))
              .append("\n");

        report.append("OVERALL PERFORMANCE SUMMARY\n");

        report.append("=".repeat(85)).append("\n");

        report.append("Total Students     : ")
              .append(students.size()).append("\n");

        report.append("Total Departments  : ")
              .append(departments.size()).append("\n");

        report.append(String.format(
            "Overall Average    : %.2f%n", overallAverage));

        report.append("Students Above 75% : ")
              .append(overallHighPerformers).append("\n");

        students.stream()
            .max(Comparator.comparingDouble(
                Student::getTotalMarks))
            .ifPresent(student -> {

                report.append("Overall Topper     : ")
                      .append(student.getStudentName())
                      .append("\n");

                report.append(String.format(
                    "Highest Total      : %.2f / 300%n",
                    student.getTotalMarks()));

                report.append(String.format(
                    "Highest Percentage : %.2f%%%n",
                    student.getPercentage()));
            });

        report.append("=".repeat(85)).append("\n");

        return report.toString();
    }

    public CompletableFuture<String> generateReportAsync() {

        List<Student> snapshot =
            studentService.getAllStudents();

        return CompletableFuture.supplyAsync(() -> {

            System.out.println(
                "Report generation running on thread: "
                + Thread.currentThread().getName());

            return generateReport(snapshot);
        });
    }
}
