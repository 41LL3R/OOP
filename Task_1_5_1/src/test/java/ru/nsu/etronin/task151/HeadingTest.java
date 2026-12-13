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
        assertEquals(heading, new Heading(2, "Мой заголовок"));
    }

    @Test
    void shouldNotBeEqualWhenLevelIsDifferent() {
        assertNotEquals(heading, new Heading(3, "Мой заголовок"));
    }
}