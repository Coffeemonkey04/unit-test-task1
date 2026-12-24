import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Task3Test {

    private Task3 task;

    @BeforeEach
    void setUp() {
        task = new Task3();
    }

    @Test
    @DisplayName("Должен вернуть количество гласных, если они есть в слове")
    void shouldReturnNumberOfVowelsWhenVowelsArePresent() {
        // Arrange & Act
        int vowels = task.countVowels("hello");

        // Assert
        assertEquals(2, vowels, "Должен вернуть 2 гласные в слове hello");
    }

    @Test
    @DisplayName("Должен вернуть 0, если нет гласных")
    void shouldReturnZeroWhenVowelsNotPresent() {
        // Arrange & Act
        int vowels = task.countVowels("xyz");

        // Assert
        assertEquals(0, vowels, "Должен вернуть 0 гласных в слове xyz");
    }

    @Test
    @DisplayName("Должен вернуть 0, если строка пустая")
    void shouldReturnZeroWhenStringIsEmpty() {
        // Arrange & Act
        int vowels = task.countVowels("");

        // Assert
        assertEquals(0, vowels, "Должен вернуть 0 гласных в пустой строке");
    }

    @Test
    @DisplayName("Должен вернуть 0, если строка null")
    void shouldReturnZeroWhenStringIsNull() {
        // Arrange & Act
        int vowels = task.countVowels(null);

        // Assert
        assertEquals(0, vowels, "Должен вернуть 0 гласных в null-строке");
    }

    @Test
    @DisplayName("Должен вернуть количество гласных со строкой верхнего регистра")
    void shouldReturnNumberOfVowelsWhenStringUpperCase() {
        // Arrange & Act
        int vowels = task.countVowels("AEIOU");

        // Assert
        assertEquals(5, vowels, "Должен вернуть 5 гласных в uppercase-строке");
    }
}
