import java.util.ArrayList;
import java.util.List;

public class Main {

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
    }
}