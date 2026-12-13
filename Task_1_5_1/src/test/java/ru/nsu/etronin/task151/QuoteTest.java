package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class QuoteTest {

    private Quote quote;

    @BeforeEach
    void setUp() {
        quote = new Quote(new Text("Мудрая мысль"));
    }

    @Test
    void shouldSerializeWithGreaterThanPrefix() {
        assertEquals("> Мудрая мысль", quote.serialize());
    }

    @Test
    void shouldPrefixEachLineOfMultilineContent() {
        MarkdownList list = new MarkdownList.Builder()
                .addItem("Пункт 1")
                .addItem("Пункт 2")
                .build();
        Quote multilineQuote = new Quote(list);

        String expected = "> - Пункт 1\n> - Пункт 2";
        assertEquals(expected, multilineQuote.serialize());
    }

    @Test
    void shouldBeEqualWhenInnerContentIsSame() {
        Quote expected = new Quote(new Text("Мудрая мысль"));
        assertEquals(expected, quote);
    }

    @Test
    void shouldNotBeEqualWhenInnerContentIsDifferent() {
        Quote expected = new Quote(new Text("Другая мысль"));
        assertNotEquals(expected, quote);
    }

    @Test
    void hashCodeShouldBeConsistentWithEquals() {
        Quote expected = new Quote(new Text("Мудрая мысль"));
        assertEquals(expected.hashCode(), quote.hashCode());
    }
}