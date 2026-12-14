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
        Element text = new Text("Обычный *текст*");
        Element bold = new Bold("Жирный");
        Element cursive = new Cursive("Курсив");
        Element crossed = new Crossed("Зачеркнутый");
        Element inline = new Inline("int x = 5;");

        System.out.println(text.serialize() + " | " + bold.serialize() + " | "
                + cursive.serialize() + " | " + crossed.serialize() + " | "
                + inline.serialize());
        System.out.println();

        Element boldCursive = new Bold(new Cursive("Жирный курсив"));
        System.out.println(boldCursive.serialize());
        System.out.println();

        Element heading = new Heading(2, "Мой заголовок");
        System.out.println(heading.serialize());
        System.out.println();

        MarkdownList list = new MarkdownList.Builder()
                .addItem("Первый пункт")
                .addItem(new Bold("Жирный пункт"))
                .addItem("Третий пункт")
                .build();
        System.out.println(list.serialize());
        System.out.println();

        Element quote = new Quote(new Text("Мудрая мысль"));
        System.out.println(quote.serialize());
        System.out.println();

        Element code = new CodeBlock("java", new Text("System.out.println(\"Hello\");"));
        System.out.println(code.serialize());

        System.out.println("\n=== Проверка equals ===");
        System.out.println("Bold(Жирный) == Bold(Жирный): "
                + new Bold("Жирный").equals(new Bold("Жирный")));
        System.out.println("Text(А) == Bold(А): " + new Text("А").equals(new Bold("А")));
        System.out.println("Cursive(А) == Cursive(А): "
                + new Cursive("А").equals(new Cursive("А")));

        try {
            new Inline("код\nв две строки");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка при создании Inline: " + e.getMessage());
        }
    }
}