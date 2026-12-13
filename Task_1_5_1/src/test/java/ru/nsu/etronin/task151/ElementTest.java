package ru.nsu.etronin.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class ElementTest {

    @Test
    void shouldSerializeAllElementsInCollection() {
        List<Element> document = new ArrayList<>();
        document.add(new Text("Текст"));
        document.add(new Bold("Жирный"));
        document.add(new Heading(1, "Заголовок"));

        StringBuilder result = new StringBuilder();
        for (Element e : document) {
            result.append(e.serialize()).append("\n");
        }

        String expected = "Текст\n**Жирный**\n# Заголовок\n";
        assertEquals(expected, result.toString());
    }

    @Test
    void shouldNotEquateDifferentClassesWithSameContent() {
        Element text = new Text("А");
        Element bold = new Bold("А");
        assertNotEquals(text, bold);
    }
}