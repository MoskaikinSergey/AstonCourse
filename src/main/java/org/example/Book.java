package org.example;

import java.util.Objects;

public class Book implements Comparable<Book>{
    private String name;
    private String author;
    private int year;
    private int countPages;

    public Book(String name, String author, int year, int countPages) {
        this.name = name;
        this.author = author;
        // Не знаю нужно ли проверять год на < 0, так как может быть и до нашей эры год
        this.year = year;
        this.countPages = countPages;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getCountPages() {
        return countPages;
    }

    public void setCountPages(int countPages) {
        this.countPages = countPages;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return year == book.year && countPages == book.countPages && Objects.equals(name, book.name) && Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, author, year, countPages);
    }

    @Override
    public String toString() {
        return "Книга: " + name +
                " " + year + " года, " +
                "автор " + author +
                " " + countPages + " страниц. ";
    }

    @Override
    public int compareTo(Book o) {
        if (this.getCountPages() > o.getCountPages()) {
            return -1;
        }
        if (this.getCountPages() < o.getCountPages()) {
            return 1;
        }
        return 0;
    }
}
