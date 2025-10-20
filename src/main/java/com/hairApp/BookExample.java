package com.hairApp;

import java.util.HashMap;
import java.util.HashMap;
import java.util.Objects;

class Book {
    String title;
    String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // Aynı nesneyse true
        if (o == null || getClass() != o.getClass()) return false; // Tür farkı varsa false
        Book book = (Book) o;

        return Objects.equals(title, book.title) && Objects.equals(author, book.author);
    }

    @Override
    public int hashCode() {

        return Objects.hash(title, author);
    }
}

public class BookExample {
    public static void main(String[] args) {
        HashMap<Book, String> map = new HashMap<>();

        Book book1 = new Book("Moby Dick", "Herman Melville");
        map.put(book1, "A-101");
        Book book2 = new Book("Moby Dick", "Herman Melville");
        System.out.println("Location found: " + map.get(book2));  // null döner
    }
}

