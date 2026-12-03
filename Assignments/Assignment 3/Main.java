import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {

    public static Optional<Student> findStudent(
            List<Student> students, int id) {

        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst();
    }

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Arun", 85));
        students.add(new Student(102, "Priya", 45));
        students.add(new Student(103, "Divya", 92));
        students.add(new Student(104, "Karthik", 50));
        students.add(new Student(105, "Meena", 78));

        System.out.println("STUDENT RECORD APPLICATION");

        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("Total Students: " + students.size());

        System.out.println("\nSTUDENT SEARCH");

        findStudent(students, 103).ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Student not found")
        );

        findStudent(students, 999).ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Student not found")
        );
    }
}