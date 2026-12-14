package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CursiveTest {

    private Cursive cursive;

    @BeforeEach
    void setUp() {
        cursive = new Cursive("Курсив");
    }

    @Test
    void shouldSerializeWithSingleAsterisk() {
        assertEquals("*Курсив*", cursive.serialize());
    }

    @Test
    void shouldEscapeAsterisksInsideContent() {
        Cursive c = new Cursive("a * b");
        assertEquals("*a \\* b*", c.serialize());
    }

    @Test
    void shouldWrapElement() {
        Cursive c = new Cursive(new Bold("текст"));
        assertEquals("***текст***", c.serialize());
    }

    @Test
    void shouldBeEqualWhenContentIsSame() {
        Cursive expected = new Cursive("Курсив");
        assertEquals(expected, cursive);
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        Cursive expected = new Cursive("Другое");
        assertNotEquals(expected, cursive);
    }

    @Test
    void shouldNotBeEqualToNull() {
        assertNotEquals(null, cursive);
    }

    @Test
    void shouldNotBeEqualToDifferentClass() {
        assertNotEquals(new Text("Курсив"), cursive);
    }

    @Test
    void shouldBeEqualToElementConstructorVersion() {
        Cursive fromString = new Cursive("Курсив");
        Cursive fromElement = new Cursive(new Text("Курсив"));
        assertEquals(fromString, fromElement);
    }

    @Test
    void hashCodeShouldBeConsistentWithEquals() {
        Cursive expected = new Cursive("Курсив");
        assertEquals(expected.hashCode(), cursive.hashCode());
    }
}