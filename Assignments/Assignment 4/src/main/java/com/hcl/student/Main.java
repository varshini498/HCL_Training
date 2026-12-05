package com.hcl.student;

public class Main {

    public static void main(String[] args) {

        GradeCalculator calculator =
                new GradeCalculator();

        double[] marks = {85, 90, 78, 92, 80};

        double total =
                calculator.calculateTotal(marks);

        double average =
                calculator.calculateAverage(marks);

        double highest =
                calculator.calculateHighest(marks);

        double lowest =
                calculator.calculateLowest(marks);

        String grade =
                calculator.calculateGrade(average);

        System.out.println(
            "===== STUDENT GRADE CALCULATOR ====="
        );

        System.out.println("Student: Priya");
        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
        System.out.println("Grade: " + grade);
    }
}