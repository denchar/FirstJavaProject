package org.example;


import java.util.*;

public class BookParser {
    public static List<Book> parseBooks(String input) {
        if (input == null || input.trim().isEmpty()) {
            return Collections.emptyList();
        }

        // 1. Удаляем внешние скобки { ... }
        String content = input.trim();
        if (!content.startsWith("{") || !content.endsWith("}")) {
            throw new IllegalArgumentException("Входная строка должна начинаться с '{' и заканчиваться '}'");
        }
        content = content.substring(1, content.length() - 1).trim();

        // 2. Ищем содержимое квадратных скобок [...]
        int start = content.indexOf('[');
        int end = content.lastIndexOf(']');
        if (start == -1 || end == -1 || start >= end) {
            throw new IllegalArgumentException("Не найден корректный блок [...]");
        }
        String listPart = content.substring(start + 1, end).trim();

        if (listPart.isEmpty()) {
            return Collections.emptyList();
        }

        // 3. Разбиваем по запятым, но учитываем, что каждая книга — ровно 4 поля.
        // Простой split(",") подходит, если в title/author нет запятых.
        String[] tokens = splitByComma(listPart);

        if (tokens.length % 4 != 0) {
            throw new IllegalArgumentException(
                    "Количество токенов не кратно 4. Ожидается по 4 поля на книгу: title, author, pages, year. Найдено: " + tokens.length
            );
        }

        List<Book> books = new ArrayList<>();
        for (int i = 0; i < tokens.length; i += 4) {
            String title = normalize(tokens[i]);
            String author = normalize(tokens[i + 1]);
            Integer pages = parseInteger(tokens[i + 2], "pages");
            Optional<Integer> year = parseIntegerOptional(tokens[i + 3], "year");
            if (year != null) {
                books.add(new Book(title, author, pages, year.get()));
            } else {
                books.add(new Book(title, author, pages));
            }

        }

        return books;
    }

    /**
     * Разбивает строку по запятым, игнорируя лишние пробелы.
     * Если в title или author могут быть запятые — нужен более сложный парсер (например, с кавычками).
     */
    private static String[] splitByComma(String s) {
        // split с регуляркой, чтобы убрать пустые элементы из-за лишних запятых
        return Arrays.stream(s.split(","))
                .map(String::trim)
                .filter(t -> !t.isEmpty() || true) // оставляем даже пустые строки как есть
                .toArray(String[]::new);
    }

    /**
     * Нормализует значение: убирает пробелы, возвращает пустую строку, если было только пробелами.
     */
    private static String normalize(String value) {
        if (value == null) return "";
        value = value.trim();
        return value.isEmpty() ? "" : value;
    }

    /**
     * Преобразует строку в Integer. Пустая строка → null.
     */
    private static Integer parseInteger(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            System.out.println("Значение поля " + fieldName + ": " + value + " Значение по умолчанию 0");
            return 0;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            System.out.println("Некорректное значение для поля " + fieldName + ": " + value + " Значение по умолчанию 0");
            return 0;
        }
    }

    private static Optional<Integer> parseIntegerOptional(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            System.out.println("Значение поля " + fieldName + ": " + value + " Значение по умолчанию null");
            return null;
        }
        try {
            return Optional.of(Integer.parseInt(value.trim()));
        } catch (NumberFormatException e) {
            System.out.println("Некорректное значение для поля " + fieldName + ": " + value + " Значение по умолчанию null");
            return null;
        }
    }
}

