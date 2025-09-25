package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.text.ParseException;
import java.time.Month;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAdd() {
        Calculator calculator = new Calculator();

        double result = calculator.add(50, -25);

        assertEquals(25, result);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-5, 6.2, 25, -2.5})
    void reverseWithParameters(double number) {
        Calculator calculator = new Calculator();

        double result = calculator.reverseNumber(number);

        assertEquals(number * -1, result);
    }


    @ParameterizedTest
    @ValueSource(strings = {"Testing", "JUnit", "SDA"})
    void verify_if_value_source_is_not_null(String word) {
        assertNotNull(word);
    }

    @ParameterizedTest
    @NullSource
    void verifyNullValue(String value) {
        assertNull(value);
    }

    @ParameterizedTest
    @EmptySource
    void verifyEmpty(String value) {
        assertEquals("", value);
    }

    @ParameterizedTest
    @EnumSource(value = Month.class, names = {"APRIL", "JUNE", "SEPTEMBER", "NOVEMBER"})
    void verifyMonthHas30Days(Month month) {
        assertEquals(30, month.length(false));
    }

    @ParameterizedTest
    @CsvSource(value = {"3, true", "6, false", "9, true"})
    void verifyOddNumber(int number, boolean expectedResult) {
        Calculator calculator = new Calculator();

        boolean result = calculator.isOdd(number);

        assertEquals(expectedResult, result);
    }

    @ParameterizedTest
    @CsvSource(value = {"2, 3, 5", "3.5, 7.4, 10.9"})
    void addWithCsv(double firstNumber, double secondNumber, double expectedSum) {
        Calculator calculator = new Calculator();

        double result = calculator.add(firstNumber, secondNumber);

        assertEquals(expectedSum, result);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/data.csv")
    void isOdd(int number, boolean expectedResult) {
        Calculator calculator = new Calculator();
        assertEquals(expectedResult, calculator.isOdd(number));
    }


    static Stream<Arguments> getValuesForAdd() {
        return Stream.of(Arguments.of(-5, 5, 0),
                Arguments.of(50, -25, 25),
                Arguments.of(2.5, 2.5, 5));
    }

    @ParameterizedTest
    @MethodSource(value = "getValuesForAdd")
    void testWithMethodSource(double firstNumber, double secondNumber, double expectedResult) {
        Calculator calculator = new Calculator();
        assertEquals(expectedResult, calculator.add(firstNumber, secondNumber));
    }

    @Test
    void divideByZero() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
        assertEquals("Cannot divide by zero", exception.getMessage());
    }

    static class Parameters implements ArgumentsProvider {
        @Override
        public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext) throws Exception {
            return Stream.of(Arguments.of(10, false), Arguments.of(5, true), Arguments.of(1, true));
        }
    }

    @ParameterizedTest
    @ArgumentsSource(Parameters.class)
    void testOddWithClassArgument(int number, boolean expectedResult) {
        assertEquals(expectedResult, calculator.isOdd(number));
    }

}