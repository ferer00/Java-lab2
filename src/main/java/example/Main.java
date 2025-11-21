package example;

public class Main {
    public static void main(String[] args) {
        try {
            StringBuffer text = new StringBuffer(
                    "Java is a powerful programming language. " +
                            "It is widely used in software development. " +
                            "Many developers love Java for its portability."
            );

            TextProcessor processor = new TextProcessor();
            StringBuffer result = processor.process(text);

            System.out.println("=== Початковий текст ===");
            System.out.println(text);

            System.out.println("\n=== Результат (відсортовані слова) ===");
            System.out.println(result);

        } catch (Exception e) {
            System.err.println("Сталася помилка: " + e.getMessage());
        }
    }
}
