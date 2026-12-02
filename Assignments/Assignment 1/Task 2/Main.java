import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;

public class Main {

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

        Predicate<Student> isPassed =
                student -> student.getMarks() >= 50;

        Function<Student, String> display =
                student -> "ID: " + student.getStudentId()
                        + ", Name: " + student.getName()
                        + ", Marks: " + student.getMarks();

        Consumer<String> print = System.out::println;

        int passedCount = 0;

        System.out.println("PASSED STUDENTS");
        System.out.println("------------------------------");

        for (Student student : students) {

            if (isPassed.test(student)) {

                String details = display.apply(student);

                print.accept(details);

                passedCount++;
            }
        }

        System.out.println("------------------------------");
        System.out.println("Total Students: " + students.size());
        System.out.println("Passed Students: " + passedCount);
        System.out.println("Failed Students: "
                + (students.size() - passedCount));
    }
}