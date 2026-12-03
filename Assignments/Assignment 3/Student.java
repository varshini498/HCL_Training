public class Student {

    private final int id;
    private final String name;
    private final int marks;

    public Student(int id, String name, int marks) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "ID must be positive");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Name cannot be empty");
        }

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                    "Marks must be between 0 and 100");
        }

        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + ", Name: " + name
                + ", Marks: " + marks;
    }
}