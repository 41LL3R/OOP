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
        if (items == null) {
            throw new IllegalArgumentException("Список элементов не может быть null");
        }
        if (items.isEmpty()) {
            throw new IllegalArgumentException("Список не может быть пустым");
        }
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

        /**
         * Проверка на null.
         *
         * @param text текст
         *
         * @return элемент списка
         */
        public Builder addItem(String text) {
            if (text == null) {
                throw new IllegalArgumentException("Текст пункта списка не может быть null");
            }
            items.add(new Text(text));
            return this;
        }

        /**
         * Проверка на null.
         *
         * @param element элемент
         *
         * @return элемент списка
         */
        public Builder addItem(Element element) {
            if (element == null) {
                throw new IllegalArgumentException("Элемент списка не может быть null");
            }
            items.add(element);
            return this;
        }

        public MarkdownList build() {
            return new MarkdownList(items);
        }
    }
}