package com.hcl.student;

import org.apache.commons.math3.stat.StatUtils;

public class GradeCalculator {

    private void validateMarks(double[] marks) {

        if (marks == null || marks.length == 0) {
            throw new IllegalArgumentException(
                "Marks cannot be empty"
            );
        }

        for (double mark : marks) {
            if (!Double.isFinite(mark)
                    || mark < 0 || mark > 100) {
                throw new IllegalArgumentException(
                    "Marks must be between 0 and 100"
                );
            }
        }
    }

    public double calculateTotal(double[] marks) {
        validateMarks(marks);
        return StatUtils.sum(marks);
    }

    public double calculateAverage(double[] marks) {
        validateMarks(marks);
        return StatUtils.mean(marks);
    }

    public double calculateHighest(double[] marks) {
        validateMarks(marks);
        return StatUtils.max(marks);
    }

    public double calculateLowest(double[] marks) {
        validateMarks(marks);
        return StatUtils.min(marks);
    }

   public String calculateGrade(double average) {

    if (average >= 80) {
        return "A";
    } else if (average >= 60) {
        return "B";
    } else if (average >= 50) {
        return "C";
    } else if (average >= 40) {
        return "D";
    } else {
        return "F";
    }
}
}