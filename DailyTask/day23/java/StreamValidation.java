import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class StreamValidation {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String testName, boolean condition) {

        if (condition) {
            System.out.println("PASS: " + testName);
            passed++;
        } else {
            System.out.println("FAIL: " + testName);
            failed++;
        }
    }

    private static boolean approximatelyEqual(
            double actual, double expected) {

        return Math.abs(actual - expected) < 0.01;
    }

    public static void main(String[] args) {

        List<Employee> employees =
                new ArrayList<>(EmployeeData.getEmployees());

        List<Employee> originalCopy = List.copyOf(employees);

        System.out.println("=== PIPELINE 1 VALIDATION ===");

        List<Employee> filtered =
                AIStreamOriginal.filterActiveEmployees(employees);

        check("Correct employee count",
                filtered.size() == 5);

        check("Only active employees",
                filtered.stream().allMatch(Employee::active));

        check("Salary strictly greater than 50000",
                filtered.stream().allMatch(e -> e.salary() > 50000));

        check("Correct employees and sorting order",
                filtered.stream()
                        .map(Employee::id)
                        .toList()
                        .equals(List.of(108, 103, 110, 101, 104)));

        check("Empty input",
                AIStreamOriginal
                        .filterActiveEmployees(List.of())
                        .isEmpty());

        System.out.println("\n=== PIPELINE 2 VALIDATION ===");

        Map<String, Double> averages =
                AIStreamOriginal.averageSalaryByDepartment(employees);

        check("Correct department count",
                averages.size() == 3);

        check("Correct IT average",
                approximatelyEqual(
                        averages.getOrDefault("IT", -1.0),
                        71666.67));

        check("Correct HR average",
                approximatelyEqual(
                        averages.getOrDefault("HR", -1.0),
                        45000));

        check("Correct Finance average",
                approximatelyEqual(
                        averages.getOrDefault("Finance", -1.0),
                        62500));

        check("Empty input",
                AIStreamOriginal
                        .averageSalaryByDepartment(List.of())
                        .isEmpty());

        List<Employee> inactiveEmployees = employees.stream()
                .filter(e -> !e.active())
                .toList();

        check("Departments without active employees excluded",
                AIStreamOriginal
                        .averageSalaryByDepartment(inactiveEmployees)
                        .isEmpty());

        System.out.println("\n=== PIPELINE 3 VALIDATION ===");

        List<Employee> topThree =
                AIStreamOriginal.topThreeActiveEmployees(employees);

        check("Correct top three count",
                topThree.size() == 3);

        check("Correct top three employees and order",
                topThree.stream()
                        .map(Employee::id)
                        .toList()
                        .equals(List.of(108, 103, 110)));

        check("Only active employees",
                topThree.stream().allMatch(Employee::active));

        check("Empty input",
                AIStreamOriginal
                        .topThreeActiveEmployees(List.of())
                        .isEmpty());

        List<Employee> twoEmployees = List.of(
                new Employee(201, "Test A", "IT", 40000, true),
                new Employee(202, "Test B", "HR", 60000, true)
        );

        check("Fewer than three active employees",
                AIStreamOriginal
                        .topThreeActiveEmployees(twoEmployees)
                        .stream()
                        .map(Employee::id)
                        .toList()
                        .equals(List.of(202, 201)));

        check("All employees inactive",
                AIStreamOriginal
                        .topThreeActiveEmployees(inactiveEmployees)
                        .isEmpty());

        System.out.println("\n=== SIDE EFFECT VALIDATION ===");

        check("Original employee list unchanged",
                employees.equals(originalCopy));

        System.out.println("\n=== FINAL TEST SUMMARY ===");

        System.out.println("Total tests: " + (passed + failed));
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("All Java stream tests passed!");
        } else {
            System.out.println("Some tests failed. Review AI code.");
            System.exit(1);
        }
    }
}