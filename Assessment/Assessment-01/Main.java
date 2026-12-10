
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();
        List<Student> students = List.of(

            new Student(101, "Subiksha", "AIML", 7, 95, 92, 96),
            new Student(102, "Varshini", "AIML", 7, 88, 90, 85),
            new Student(103, "Kalaimathi", "AIML", 7, 82, 86, 89),
            new Student(104, "Priya", "AIML", 7, 70, 72, 68),

            new Student(105, "Adharsh", "CSE", 7, 92, 94, 90),
            new Student(106, "Rahul", "CSE", 7, 78, 80, 82),
            new Student(107, "Arun", "CSE", 7, 65, 68, 72),

            new Student(108, "Sneha", "IT", 7, 90, 88, 92),
            new Student(109, "Ridhu", "IT", 7, 80, 84, 85),
            new Student(110, "Divya", "IT", 7, 75, 75, 75)
        );
        students.forEach(service::addStudent);
        printSection("STUDENT PERFORMANCE ANALYTICS SYSTEM");

        printSection("1. ALL STUDENT RECORDS");

        service.displayAllStudents();

        printSection("2. STUDENTS SCORING ABOVE 75%");

        List<Student> highPerformers =
            service.filterHighPerformers();

        StudentService.printHeader();

        highPerformers.forEach(System.out::println);

        System.out.println(
            "\nTotal High Performers: " + highPerformers.size());

        printSection("3. OVERALL AVERAGE MARKS");

        System.out.printf(
            "Overall Average Marks: %.2f%n",
            service.calculateAverageMarks()
        );

        printSection("4. STUDENT WITH HIGHEST TOTAL MARKS");

        service.findTopper().ifPresentOrElse(
            student -> {
                System.out.println(
                    "Student Name : " + student.getStudentName());

                System.out.println(
                    "Department   : " + student.getDepartment());

                System.out.println(
                    "Total Marks  : " + student.getTotalMarks());

                System.out.printf(
                    "Percentage   : %.2f%%%n",
                    student.getPercentage());
            },
            () -> System.out.println("No student records available.")
        );

        printSection("5. DEPARTMENT-WISE STUDENT GROUPING");

        Map<String, List<Student>> departments =
            new TreeMap<>(service.groupByDepartment());

        departments.forEach((department, studentList) -> {

            System.out.println("\nDepartment: " + department);

            StudentService.printHeader();

            studentList.forEach(System.out::println);
        });

        printSection("6. STUDENTS SORTED BY TOTAL MARKS");

        StudentService.printHeader();

        service.sortByTotalMarks()
               .forEach(System.out::println);

        printSection("7. STUDENT SEARCH USING OPTIONAL");

        System.out.println("Searching for Student ID: 101");

        service.findStudentById(101).ifPresentOrElse(
            student -> System.out.println(
                "Student Found: " + student.getStudentName()),
            () -> System.out.println("Student not found.")
        );

        System.out.println("\nSearching for Student ID: 999");

        service.findStudentById(999).ifPresentOrElse(
            student -> System.out.println(
                "Student Found: " + student.getStudentName()),
            () -> System.out.println("Student not found.")
        );

        printSection("8. ASYNCHRONOUS REPORT GENERATION");

        PerformanceReport reportGenerator =
            new PerformanceReport(service);

        System.out.println(
            "Main thread: " + Thread.currentThread().getName());

        System.out.println("Starting report generation...");

        CompletableFuture<String> reportFuture =
            reportGenerator.generateReportAsync();

        System.out.println(
            "Main thread continues processing other tasks.");

        printSection("9. TOP THREE STUDENTS");

        List<Student> topStudents =
            service.getTopThreeStudents();

        for (int i = 0; i < topStudents.size(); i++) {

            Student student = topStudents.get(i);

            System.out.printf(
                "Rank %d: %s - %.2f / 300%n",
                i + 1,
                student.getStudentName(),
                student.getTotalMarks()
            );
        }

        printSection("10. DEPARTMENT-WISE AVERAGE MARKS");

        new TreeMap<>(service.getDepartmentAverage())
            .forEach((department, average) ->
                System.out.printf(
                    "%s: %.2f%n", department, average));

        printSection("11. DEPARTMENT-WISE STUDENT COUNT");

        new TreeMap<>(service.getDepartmentCount())
            .forEach((department, count) ->
                System.out.println(
                    department + ": " + count));

        printSection("12. IMMUTABLE COLLECTION VALIDATION");

        List<Student> immutableStudents =
            service.getAllStudents();

        try {
            immutableStudents.add(students.get(0));

        } catch (UnsupportedOperationException e) {

            System.out.println(
                "Immutable collection verified successfully.");

            System.out.println(
                "Student collection cannot be modified externally.");
        }

        printSection("13. FINAL PERFORMANCE REPORT");

        try {

            String finalReport = reportFuture.join();

            System.out.println(finalReport);

        } catch (java.util.concurrent.CompletionException e) {

            System.out.println(
                "Report generation failed: " + e.getCause());
        }

        printSection("APPLICATION EXECUTION COMPLETED");
    }

    private static void printSection(String title) {

        System.out.println("\n" + "=".repeat(85));
        System.out.println(title);
        System.out.println("=".repeat(85));
    }
}
