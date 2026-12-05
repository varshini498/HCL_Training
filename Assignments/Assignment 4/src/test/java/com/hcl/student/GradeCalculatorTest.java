package com.hcl.student;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private final GradeCalculator calculator =
            new GradeCalculator();

    private final double[] marks =
            {85, 90, 78, 92, 80};

    @Test
    void testTotal() {
        assertEquals(425.0,
            calculator.calculateTotal(marks), 0.001);
    }

    @Test
    void testAverage() {
        assertEquals(85.0,
            calculator.calculateAverage(marks), 0.001);
    }

    @Test
    void testHighest() {
        assertEquals(92.0,
            calculator.calculateHighest(marks), 0.001);
    }

    @Test
    void testLowest() {
        assertEquals(78.0,
            calculator.calculateLowest(marks), 0.001);
    }

    @Test
    void testGradeA() {
        assertEquals("A",
            calculator.calculateGrade(85));
    }

    @Test
    void testGradeB() {
        assertEquals("B",
            calculator.calculateGrade(65));
    }

    @Test
    void testGradeC() {
        assertEquals("C",
            calculator.calculateGrade(55));
    }

    @Test
    void testGradeD() {
        assertEquals("D",
            calculator.calculateGrade(45));
    }

    @Test
    void testGradeF() {
        assertEquals("F",
            calculator.calculateGrade(30));
    }

    @Test
    void testInvalidMarks() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateAverage(
                new double[]{85, -10}
            )
        );
    }

    @Test
    void testEmptyMarks() {
        assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateAverage(
                new double[]{}
            )
        );
    }
}