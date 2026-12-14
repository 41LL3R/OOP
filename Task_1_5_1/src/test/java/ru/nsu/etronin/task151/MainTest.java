package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void mainShouldPrintAllElementsAndCorrectEqualsResults() {
        Main.main(new String[]{});
        String output = outContent.toString();

        assertTrue(output.contains("Обычный \\*текст\\* | **Жирный** |"
                + " *Курсив* | ~~Зачеркнутый~~ | `int x = 5;`"));
        assertTrue(output.contains("***Жирный курсив***"));
        assertTrue(output.contains("## Мой заголовок"));
        assertTrue(output.contains("- Первый пункт"));
        assertTrue(output.contains("> Мудрая мысль"));
        assertTrue(output.contains("```java"));
        assertTrue(output.contains("Ошибка при создании Inline: Однострочный"
                + " код (Inline) не может содержать переносы строк."));
    }
}