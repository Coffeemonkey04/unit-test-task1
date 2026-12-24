import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {
    private StringUtils util;

    @BeforeEach
    void setUp() {
        util = new StringUtils();
    }

    @DisplayName("True при палиндроме")
    @Test
    void shouldReturnTrueWhenPalindrome() {
        // Arrange & Act
        boolean result = util.isPalindrome("level");

        // Assert
        assertTrue(result, "Должен вернуть true при палиндроме");
    }

    @DisplayName("False если не палиндром")
    @Test
    void shouldReturnFalseWhenNotPalindrome() {
        // Arrange & Act
        boolean result = util.isPalindrome("hello");

        // Assert
        assertFalse(result, "Должен вернуть false, если не палиндром");
    }

    @DisplayName("True при пустой строке")
    @Test
    void shouldReturnTrueWhenStringIsEmpty() {
        // Arrange & Act
        boolean result = util.isPalindrome("");

        // Assert
        assertTrue(result, "Должен вернуть true при палиндроме");
    }

    @DisplayName("False при null-строке")
    @Test
    void shouldReturnFalseWhenNull() {
        // Arrange & Act
        boolean result = util.isPalindrome(null);

        // Assert
        assertFalse(result, "Должен вернуть false при null-строке");
    }

    @DisplayName("True, если палиндром, но с разными регистрами")
    @Test
    void shouldReturnTrueWhenVariousRegisters() {
        // Arrange & Act
        boolean result = util.isPalindrome("RaceCar");

        // Assert
        assertTrue(result, "Должен вернуть true при одинаковых строках с разными регистрами");
    }
}
