package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MarkdownListTest {

    private MarkdownList list;

    @BeforeEach
    void setUp() {
        list = new MarkdownList.Builder()
                .addItem("Пункт 1")
                .addItem("Пункт 2")
                .build();
    }

    @Test
    void shouldBuildListWithTwoItems() {
        String expected = "- Пункт 1\n- Пункт 2\n";
        assertEquals(expected, list.serialize());
    }

    @Test
    void shouldAcceptFormattedElementsAsItems() {
        MarkdownList formattedList = new MarkdownList.Builder()
                .addItem("Обычный")
                .addItem(new Bold("Жирный"))
                .build();

        String expected = "- Обычный\n- **Жирный**\n";
        assertEquals(expected, formattedList.serialize());
    }

    @Test
    void shouldBeEqualWhenItemsAreSame() {
        MarkdownList expected = new MarkdownList.Builder()
                .addItem("Пункт 1")
                .addItem("Пункт 2")
                .build();
        assertEquals(expected, list);
    }

    @Test
    void shouldNotBeEqualWhenItemsAreDifferent() {
        MarkdownList expected = new MarkdownList.Builder()
                .addItem("Другой пункт")
                .build();
        assertNotEquals(expected, list);
    }

    @Test
    void hashCodeShouldBeConsistentWithEquals() {
        MarkdownList expected = new MarkdownList.Builder()
                .addItem("Пункт 1")
                .addItem("Пункт 2")
                .build();
        assertEquals(expected.hashCode(), list.hashCode());
    }

    @Test
    void shouldNotBeEqualToNull() {
        assertNotEquals(null, list);
    }
}