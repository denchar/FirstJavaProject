package org.example;

import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        try {
            byte[] readBook = Files.readAllBytes(Paths.get("C:\\JavaProjects\\FistJavaProject\\JavaProject2\\src\\main\\java\\org\\example\\BooksFile.txt"));
            List<Book> bookList = BookParser.parseBooks(new String(readBook));

            byte[] readStudent = Files.readAllBytes(Paths.get("C:\\JavaProjects\\FistJavaProject\\JavaProject2\\src\\main\\java\\org\\example\\StudentsFile.txt"));
            List<Student> listOfStudentsAndBooks = StudentParser.parseStudents(new String(readStudent));

            listOfStudentsAndBooks
                    .stream()
                    .map(item -> new Student(item.getStudentName(), getFiveBookList(bookList)))
                    .peek(item -> System.out.println("Студент " + item.toString()))
                    .map(Student::getBookList)
                    .flatMap(Collection::stream)
                    .sorted(Comparator.comparing(Book::getPages))
                    .distinct()
                    .filter(book -> {
                                if (book.getYear().isEmpty()) {
                                    return true;
                                } else {
                                    return book.getYear().get() > 2000;
                                }
                            }
                    )
                    .limit(3)
                    .map(Book::getYear)
                    .findFirst()
                    .ifPresent(item -> {
                        if (item.isPresent()) {
                            System.out.println("Год выпуска книги " + item.get());
                        } else {
                            System.out.println("Такая книга отсутствует ");
                        }
                    });

            ;


        } catch (FileNotFoundException e) {
            System.out.println("error FileNotFoundException " + e.getLocalizedMessage());
        } catch (Exception e) {
            System.out.println("error " + e.getLocalizedMessage());
        } finally {
            System.out.println("finally block");
        }
    }

    public static List<Book> getFiveBookList(List<Book> list) {
        List<Book> listCopy = new ArrayList<>(list);
        Collections.shuffle(listCopy);
        return listCopy.subList(0, 5);
    }


}