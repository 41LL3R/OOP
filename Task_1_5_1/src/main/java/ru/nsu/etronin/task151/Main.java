package ru.nsu.etronin.task151;

/**
 * Главный класс.
 */
public class Main {

    /**
     * Тест.
     *
     * @param args аргументы
     */
    public static void main(String[] args) {
        // 1. Текст с форматированием и экранированием
        Element text = new Text("Обычный *текст*");
        Element bold = new Bold("Жирный");
        Element cursive = new Cursive("Курсив");
        Element crossed = new Crossed("Зачеркнутый");
        Element inline = new Inline("int x = 5;");

        System.out.println(text.serialize() + " | " + bold.serialize() + " | " +
                cursive.serialize() + " | " + crossed.serialize() + " | " +
                inline.serialize());

        // 2. Комбинирование стилей (Жирный курсив)
        Element boldCursive = new Bold(new Cursive("Жирный курсив"));
        System.out.println(boldCursive.serialize());

        // 3. Заголовок
        Element heading = new Heading(2, "Мой заголовок");
        System.out.println(heading.serialize());

        // 4. Список
        MarkdownList list = new MarkdownList.Builder()
                .addItem("Первый пункт")
                .addItem(new Bold("Жирный пункт"))
                .build();
        System.out.println(list.serialize());

        // 5. Цитата
        Element quote = new Quote(new Text("Мудрая мысль"));
        System.out.println(quote.serialize());

        // 6. Блок кода
        Element code = new CodeBlock("java", new Text("System.out.println(\"Hello\");"));
        System.out.println(code.serialize());

        // Проверка исключения в Inline
        try {
            Element badInline = new Inline("код\nв две строки");
            System.out.println(badInline.serialize());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании Inline: " + e.getMessage());
        }
    }
}