package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentParser {
    public static List<Student> parseStudents(String input) {
        if (input == null || input.trim().isEmpty()) {
            return Collections.emptyList();
        }

        String s = input.trim();

        // Ожидаем формат {[...]}
        if (!s.startsWith("{") || !s.endsWith("}")) {
            throw new IllegalArgumentException("Входная строка должна начинаться с '{' и заканчиваться '}'");
        }

        s = s.substring(1, s.length() - 1).trim();

        int startArray = s.indexOf('[');
        int endArray = findMatchingBracket(s, startArray, '[', ']');

        if (startArray == -1 || endArray == -1) {
            throw new IllegalArgumentException("Не найден корректный массив [...]");
        }

        String arrayContent = s.substring(startArray + 1, endArray).trim();
        if (arrayContent.isEmpty()) {
            return Collections.emptyList();
        }

        List<Student> students = new ArrayList<>();
        int pos = 0;

        while (pos < arrayContent.length()) {
            pos = skipWhitespaceAndCommas(arrayContent, pos);
            if (pos >= arrayContent.length()) break;

            String name = readQuotedString(arrayContent, pos);
            if (name == null) {
                System.out.println("Ожидалось имя студента в кавычках");
                name="wrong_name";

            }
            pos += name.length() + 2; // +2 на кавычки

            students.add(new Student(name, null)); // bookList всегда null
        }

        return students;
    }

    // --- Вспомогательные методы ---

    private static int skipWhitespaceAndCommas(String s, int pos) {
        while (pos < s.length() && (Character.isWhitespace(s.charAt(pos)) || s.charAt(pos) == ',')) {
            pos++;
        }
        return pos;
    }

    private static String readQuotedString(String s, int startPos) {
        if (startPos >= s.length() || s.charAt(startPos) != '"') {
            return null;
        }
        int i = startPos + 1;
        StringBuilder sb = new StringBuilder();
        while (i < s.length()) {
            char c = s.charAt(i);
            if (c == '"') {
                return sb.toString();
            } else if (c == '\\' && i + 1 < s.length()) {
                char next = s.charAt(i + 1);
                if (next == '"' || next == '\\') {
                    sb.append(next);
                    i += 2;
                    continue;
                } else {
                    sb.append(c);
                    i++;
                    continue;
                }
            } else {
                sb.append(c);
                i++;
            }
        }
        throw new IllegalArgumentException("Незакрытая строка в кавычках, начиная с позиции: " + startPos);
    }

    private static int findMatchingBracket(String s, int start, char open, char close) {
        int depth = 0;
        for (int i = start; i < s.length(); i++) {
            if (s.charAt(i) == open) {
                depth++;
            } else if (s.charAt(i) == close) {
                depth--;
                if (depth == 0) {
                    return i;
                }
            }
        }
        return -1;
    }
}

