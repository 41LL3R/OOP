package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InlineTest {

    private Inline inline;

    @BeforeEach
    void setUp() {
        inline = new Inline("int x = 5;");
    }

    @Test
    void shouldSerializeWithBackticks() {
        assertEquals("`int x = 5;`", inline.serialize());
    }

    @Test
    void shouldThrowWhenCreatedWithNewlineInString() {
        assertThrows(IllegalArgumentException.class, () -> new Inline("код\nвторая строка"));
    }

    @Test
    void shouldThrowWhenCreatedWithCarriageReturn() {
        assertThrows(IllegalArgumentException.class, () -> new Inline("код\rвторая строка"));
    }

    @Test
    void shouldThrowWhenWrappingMultilineElement() {
        MarkdownList list = new MarkdownList.Builder()
                .addItem("Пункт 1")
                .addItem("Пункт 2")
                .build();
        assertThrows(IllegalArgumentException.class, () -> new Inline(list));
    }

    @Test
    void shouldWrapSingleLineElement() {
        Inline inl = new Inline(new Bold("код"));
        assertEquals("`**код**`", inl.serialize());
    }

    @Test
    void shouldBeEqualWhenContentIsSame() {
        Inline expected = new Inline("int x = 5;");
        assertEquals(expected, inline);
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        Inline expected = new Inline("int y = 10;");
        assertNotEquals(expected, inline);
    }

    @Test
    void shouldNotBeEqualToNull() {
        assertNotEquals(null, inline);
    }

    @Test
    void shouldNotBeEqualToDifferentClass() {
        assertNotEquals(new Text("int x = 5;"), inline);
    }

    @Test
    void shouldBeEqualToElementConstructorVersion() {
        Inline fromString = new Inline("int x = 5;");
        Inline fromElement = new Inline(new Text("int x = 5;"));
        assertEquals(fromString, fromElement);
    }

    @Test
    void hashCodeShouldBeConsistentWithEquals() {
        Inline expected = new Inline("int x = 5;");
        assertEquals(expected.hashCode(), inline.hashCode());
    }
}