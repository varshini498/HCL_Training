package com.hcl.testing;

import com.hcl.testing.service.GradeCalculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private final GradeCalculator calculator =
            new GradeCalculator();

    @Test
    void testGradeCalculation() {
        assertEquals("DISTINCTION",
                calculator.calculateGrade(85));
    }

    @ParameterizedTest
    @CsvSource({
        "0, FAIL",
        "49, FAIL",
        "50, PASS",
        "74, PASS",
        "75, DISTINCTION",
        "100, DISTINCTION"
    })
    void testBoundaryMarks(int marks, String expectedGrade) {

        assertEquals(expectedGrade,
                calculator.calculateGrade(marks));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, 101})
    void testInvalidMarks(int marks) {

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateGrade(marks));
    }
}