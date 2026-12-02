public class GradeTest {

    public static void main(String[] args) {

        int[] marks = {
            0, 49, 50, 59, 60, 74,
            75, 89, 90, 100, -1, 101
        };

        for (int mark : marks) {
            try {
                System.out.println(
                    mark + " -> " + Main.calculateGrade(mark)
                );
            } catch (IllegalArgumentException e) {
                System.out.println(
                    mark + " -> " + e.getMessage()
                );
            }
        }
    }
}