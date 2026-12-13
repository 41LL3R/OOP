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
        CodeBlock expected = new CodeBlock("java", new Text("int x = 5;"));
        assertEquals(expected, codeBlock);
    }

    @Test
    void shouldNotBeEqualWhenLanguageIsDifferent() {
        CodeBlock expected = new CodeBlock("python", new Text("int x = 5;"));
        assertNotEquals(expected, codeBlock);
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        CodeBlock expected = new CodeBlock("java", new Text("int y = 10;"));
        assertNotEquals(expected, codeBlock);
    }

    @Test
    void hashCodeShouldBeConsistentWithEquals() {
        CodeBlock expected = new CodeBlock("java", new Text("int x = 5;"));
        assertEquals(expected.hashCode(), codeBlock.hashCode());
    }

    @Test
    void shouldNotBeEqualToNull() {
        assertNotEquals(null, codeBlock);
    }
}