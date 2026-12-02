import java.util.ArrayList;
import java.util.List;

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

        System.out.println("STUDENT DETAILS");
        System.out.println("------------------------------");

        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("------------------------------");
        System.out.println("Total Students: " + students.size());
    }
}