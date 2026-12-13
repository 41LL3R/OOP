package ru.nsu.etronin.task151;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Списки.
 */
public class MarkdownList extends Element {
    private final List<Element> items;

    private MarkdownList(List<Element> items) {
        this.items = items;
    }

    @Override
    public String serialize() {
        StringBuilder sb = new StringBuilder();
        for (Element item : items) {
            sb.append("- ").append(item.serialize()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MarkdownList that = (MarkdownList) o;
        return Objects.equals(items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items);
    }

    /**
     * Строитель списка.
     */
    public static class Builder {
        private final List<Element> items = new ArrayList<>();

        public Builder addItem(String text) {
            items.add(new Text(text));
            return this;
        }

        public Builder addItem(Element element) {
            items.add(element);
            return this;
        }

        public MarkdownList build() {
            return new MarkdownList(items);
        }
    }
}
