import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
public class AIStreamOriginal {

    public static List<Employee> filterActiveEmployees(List<Employee> employees) {
        return employees.stream()
                .filter(Employee::active)
                .filter(employee -> employee.salary() > 50_000)
                .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                .toList();
    }
    public static Map<String, Double> averageSalaryByDepartment(List<Employee> employees) {
    return employees.stream()
            .filter(Employee::active)
            .collect(Collectors.groupingBy(
                    Employee::department,
                    Collectors.averagingDouble(Employee::salary)
            ));
}
public static List<Employee> topThreeActiveEmployees(List<Employee> employees) {
    return employees.stream()
            .filter(Employee::active)
            .sorted(Comparator.comparingDouble(Employee::salary).reversed())
            .limit(3)
            .toList();
}

    public static void main(String[] args) {
        List<Employee> employees = EmployeeData.getEmployees();
        List<Employee> filteredEmployees = filterActiveEmployees(employees);
        List<Employee> topThreeEmployees = topThreeActiveEmployees(employees);

        filteredEmployees.forEach(System.out::println);
        Map<String, Double> averageSalaries =
        averageSalaryByDepartment(employees);
        System.out.println(averageSalaries);
        topThreeEmployees.forEach(System.out::println);
    }
}