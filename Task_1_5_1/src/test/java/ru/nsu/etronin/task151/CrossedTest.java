package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CrossedTest {

    private Crossed crossed;

    @BeforeEach
    void setUp() {
        crossed = new Crossed("Зачеркнутый");
    }

    @Test
    void shouldSerializeWithDoubleTildes() {
        assertEquals("~~Зачеркнутый~~", crossed.serialize());
    }

    @Test
    void shouldWrapCursiveElement() {
        Crossed c = new Crossed(new Cursive("текст"));
        assertEquals("~~*текст*~~", c.serialize());
    }

    @Test
    void shouldBeEqualWhenContentIsSame() {
        Crossed expected = new Crossed("Зачеркнутый");
        assertEquals(expected, crossed);
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        Crossed expected = new Crossed("Другое");
        assertNotEquals(expected, crossed);
    }

    @Test
    void shouldNotBeEqualToNull() {
        assertNotEquals(null, crossed);
    }

    @Test
    void shouldNotBeEqualToDifferentClass() {
        assertNotEquals(new Text("Зачеркнутый"), crossed);
    }

    @Test
    void shouldBeEqualToElementConstructorVersion() {
        Crossed fromString = new Crossed("Зачеркнутый");
        Crossed fromElement = new Crossed(new Text("Зачеркнутый"));
        assertEquals(fromString, fromElement);
    }

    @Test
    void hashCodeShouldBeConsistentWithEquals() {
        Crossed expected = new Crossed("Зачеркнутый");
        assertEquals(expected.hashCode(), crossed.hashCode());
    }
}