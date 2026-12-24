import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Сложение двух чисел")
    void shouldAddTwoNumbers () {
        // Arrange
        int a = -2;
        int b = -3;
        int result;

        // Act
        result = calculator.add(a, b);

        // Assert
        assertEquals(-5, result, "Сумма должна быть равна -5");
    }

    @Test
    @DisplayName("Вычитание двух чисел")
    void shouldSubtractTwoNumbers() {
        // Arrange
        int a = 2;
        int b = 3;
        int result;

        // Act
        result = calculator.subtract(a, b);

        // Assert
        assertEquals(-1, result, "Разница должна быть равна -1");
    }

    @Test
    @DisplayName("Умножение двух чисел")
    void shouldMultiplyTwoNumbers() {
        // Arrange
        int a = 2;
        int b = 3;
        int result;

        // Act
        result = calculator.multiply(a, b);

        // Assert
        assertEquals(6, result, "Результат умножения должен быть равен 6");
    }

    @Test
    @DisplayName("Деление двух чисел")
    void shouldDivideTwoNumbers(){
        // Arrange
        int a = 3;
        int b = 2;
        double result;

        // Act
        result = calculator.divide(a, b);

        // Assert
        assertEquals(1.5, result, "Результат деления должен быть равен 1.5");
    }

    @Test
    @DisplayName("Выброс исключения при делении на ноль")
    void shouldThrowExceptionWhenDividingByZero() {
        // Arrange
        int a = 3;
        int b = 0;

        // Act & Assert
        assertThrows(ArithmeticException.class, () -> calculator.divide(a, b), "Нельзя делить на ноль!");
    }
}
