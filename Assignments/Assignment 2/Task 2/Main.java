import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {

    public static Optional<Student> searchStudent(
            List<Student> students, int id) {

        return students.stream()
                .filter(student -> student.getStudentId() == id)
                .findFirst();
    }

    public static void displaySearchResult(
            List<Student> students, int id) {

        System.out.println("Searching Student ID: " + id);

        Optional<Student> result = searchStudent(students, id);

        result.ifPresentOrElse(
                student -> System.out.println(student),
                () -> System.out.println("Student not found.")
        );

        System.out.println("------------------------------");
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

        System.out.println("STUDENT SEARCH USING OPTIONAL");
        System.out.println("------------------------------");

        displaySearchResult(students, 103);
        displaySearchResult(students, 999);
        displaySearchResult(students, 101);
        displaySearchResult(students, 110);
        displaySearchResult(students, -1);
        displaySearchResult(new ArrayList<>(), 101);
    }
}