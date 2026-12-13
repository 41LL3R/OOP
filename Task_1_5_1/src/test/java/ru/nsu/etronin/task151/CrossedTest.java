package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
}