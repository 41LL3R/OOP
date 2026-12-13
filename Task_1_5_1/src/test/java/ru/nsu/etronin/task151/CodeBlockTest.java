package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CodeBlockTest {

    private CodeBlock codeBlock;

    @BeforeEach
    void setUp() {
        codeBlock = new CodeBlock("java", new Text("int x = 5;"));
    }

    @Test
    void shouldSerializeWithTripleBackticksAndLanguage() {
        String expected = "```java\nint x = 5;\n```";
        assertEquals(expected, codeBlock.serialize());
    }

    @Test
    void shouldBeEqualWhenLanguageAndContentAreSame() {
        assertEquals(codeBlock, new CodeBlock("java", new Text("int x = 5;")));
    }

    @Test
    void shouldNotBeEqualWhenLanguageIsDifferent() {
        assertNotEquals(codeBlock, new CodeBlock("python", new Text("int x = 5;")));
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        assertNotEquals(codeBlock, new CodeBlock("java", new Text("int y = 10;")));
    }
}