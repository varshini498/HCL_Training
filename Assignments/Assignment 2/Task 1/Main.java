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

        long passedCount = students.stream()
                .filter(student -> student.getMarks() >= 50)
                .count();

        int highestMark = students.stream()
                .mapToInt(Student::getMarks)
                .max()
                .orElse(0);

        double averageMark = students.stream()
                .mapToInt(Student::getMarks)
                .average()
                .orElse(0.0);

        System.out.println("STUDENT PERFORMANCE ANALYSIS");
        System.out.println("------------------------------");
        System.out.println("Total Students: " + students.size());
        System.out.println("Passed Students: " + passedCount);
        System.out.println("Failed Students: "
                + (students.size() - passedCount));
        System.out.println("Highest Mark: " + highestMark);
        System.out.printf("Average Mark: %.2f%n", averageMark);
    }
}