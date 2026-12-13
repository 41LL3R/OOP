package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HeadingTest {

    private Heading heading;

    @BeforeEach
    void setUp() {
        heading = new Heading(2, "Мой заголовок");
    }

    @Test
    void shouldSerializeWithCorrectNumberOfHashes() {
        assertEquals("## Мой заголовок", heading.serialize());
    }

    @Test
    void shouldThrowExceptionWhenLevelIsTooLow() {
        assertThrows(IllegalArgumentException.class, () -> new Heading(0, "Текст"));
    }

    @Test
    void shouldThrowExceptionWhenLevelIsTooHigh() {
        assertThrows(IllegalArgumentException.class, () -> new Heading(7, "Текст"));
    }

    @Test
    void shouldBeEqualWhenLevelAndTextAreSame() {
        Heading expected = new Heading(2, "Мой заголовок");
        assertEquals(expected, heading);
    }

    @Test
    void shouldNotBeEqualWhenLevelIsDifferent() {
        Heading expected = new Heading(3, "Мой заголовок");
        assertNotEquals(expected, heading);
    }

    @Test
    void shouldSerializeLevel1And6() {
        assertEquals("# Уровень 1", new Heading(1, "Уровень 1").serialize());
        assertEquals("###### Уровень 6", new Heading(6, "Уровень 6").serialize());
    }

    @Test
    void hashCodeShouldBeConsistentWithEquals() {
        Heading expected = new Heading(2, "Мой заголовок");
        assertEquals(expected.hashCode(), heading.hashCode());
    }

    @Test
    void shouldNotBeEqualToNull() {
        assertNotEquals(null, heading);
    }
}