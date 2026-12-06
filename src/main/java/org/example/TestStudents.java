package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class TestStudents {

    public static List<Student> getStudentsFromFile(String filePath) {
        // Функция для получения списка студентов из файла
        List<Student> students = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(Path.of(filePath));
            for (int i = 0; i < lines.size(); i++) {
                String studentName = "";
                int studentAge = -1;
                String currentLine = lines.get(i);
                if (currentLine.startsWith("STUDENT:")) {
                    // Если строка начинается со STUDENT: то разделяем её и записываем в переменные данные
                    String studentData = currentLine.substring("STUDENT:".length());
                    String[] parts = studentData.split(";");
                    studentName = parts[0];
                    studentAge = Integer.parseInt(parts[1]);
                    List<Book> books = new ArrayList<>();
                    while (i < lines.size() - 1 && lines.get(i + 1).startsWith("BOOK:") && studentAge != -1) {
                        // Если строка после студента начинается с BOOK: то в цикле перебираем данные для
                        // каждой строки с книгой, разделяем, создаем объект и добавляем его в список книг
                        i++;
                        String bookData = lines.get(i).substring("BOOK:".length());
                        String[] bookParts = bookData.split(";");
                        Book book = new Book(bookParts[0],
                                bookParts[1],
                                Integer.parseInt(bookParts[2]),
                                Integer.parseInt(bookParts[3]));
                        books.add(book);

                    }
                    try {
                        // Создаем студента и проверяем на количество книг
                        students.add(new Student(studentName, studentAge, books));
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Не удалось открыть файл");
        }
        return students;
    }

    public static void main(String[] args) {
        String filePath = "src/main/resources/students.txt";
        List<Student> students = getStudentsFromFile(filePath);
        students.stream().
            peek(System.out::println).
            map(student -> student.getBooks()).
            flatMap(books -> books.stream()).
            // В задании написано сначала отсортировать потом оставить только уникальные, а в подсказке наоборот.
            // Сделал по ТЗ
            sorted().
            distinct().
            filter(book -> book.getYear() >= 2000).
            limit(3).
            map(book -> book.getYear()).
            findFirst().
            ifPresentOrElse(year -> System.out.println("Год книги: " + year),
                    () -> System.out.println("Книги не нашлось"));
    }
}