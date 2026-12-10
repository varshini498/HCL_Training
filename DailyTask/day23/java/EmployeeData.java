import java.util.List;

public class EmployeeData {

    public static List<Employee> getEmployees() {

        return List.of(
            new Employee(101, "Ridhu", "IT", 60000, true),
            new Employee(102, "Meena", "HR", 40000, true),
            new Employee(103, "Adharsh", "IT", 75000, true),
            new Employee(104, "Priya", "Finance", 55000, true),
            new Employee(105, "Arun", "IT", 45000, false),
            new Employee(106, "Divya", "HR", 50000, true),
            new Employee(107, "Karthik", "Finance", 65000, false),
            new Employee(108, "Sneha", "IT", 80000, true),
            new Employee(109, "Anitha", "HR", 35000, false),
            new Employee(110, "Varshini", "Finance", 70000, true)
        );
    }

    public static void main(String[] args) {

        List<Employee> employees = getEmployees();

        employees.forEach(System.out::println);

        System.out.println(
            "Total employees: " + employees.size()
        );
    }
}