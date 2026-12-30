package com.hcl.fee;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class FeeCalculatorTest {

    private FeeCalculator calculator;

    @BeforeAll
    static void beforeAll() {
        System.out.println("Starting FeeCalculator tests");
    }

    @BeforeEach
    void setUp() {
        calculator = new FeeCalculator();
    }

    @Test
    @DisplayName("Calculate fee for a normal student")
    void testNormalFee() {

        // Arrange
        int marks = 45;
        double expected = 50000.0;

        // Act
        double actual = calculator.calculateFee(marks);

        // Assert
        assertEquals(expected, actual, 0.001);
    }

    @ParameterizedTest
    @DisplayName("Verify normal and boundary values")
    @CsvSource({
        "0, 50000",
        "45, 50000",
        "59, 50000",
        "60, 45000",
        "74, 45000",
        "75, 40000",
        "89, 40000",
        "90, 35000",
        "95, 35000",
        "100, 35000"
    })
    void testFeeCalculation(int marks, double expected) {

        double actual = calculator.calculateFee(marks);

        assertEquals(expected, actual, 0.001);
    }

    @ParameterizedTest
    @MethodSource("invalidMarks")
    @DisplayName("Reject invalid marks")
    void testInvalidMarks(int marks) {

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> calculator.calculateFee(marks)
        );

        assertEquals(
            "Marks must be between 0 and 100",
            exception.getMessage()
        );
    }

    static Stream<Integer> invalidMarks() {
        return Stream.of(-1, 101, -10, 150);
    }

    @Test
    @DisplayName("Verify all scholarship categories")
    void testAllScholarships() {

        assertAll(
            () -> assertEquals(
                50000.0, calculator.calculateFee(50), 0.001),
            () -> assertEquals(
                45000.0, calculator.calculateFee(65), 0.001),
            () -> assertEquals(
                40000.0, calculator.calculateFee(80), 0.001),
            () -> assertEquals(
                35000.0, calculator.calculateFee(95), 0.001)
        );
    }

    @AfterEach
    void tearDown() {
        calculator = null;
    }

    @AfterAll
    static void afterAll() {
        System.out.println("FeeCalculator tests completed");
    }
}