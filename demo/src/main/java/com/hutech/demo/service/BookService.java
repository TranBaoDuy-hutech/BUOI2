package com.hutech.demo.service;

import com.hutech.demo.model.Book;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
    private List<Book> books = new ArrayList<>();

    // Constructor này sẽ tự động chạy khi bạn nhấn Run ứng dụng
    public BookService() {
        books.add(new Book(1, "Lập trình Java 21", "Tác giả Hutech"));
        books.add(new Book(2, "Spring Boot Không Lombok", "Tác giả Gemini"));
        books.add(new Book(3, "Hướng dẫn dùng Postman", "Tác giả Microservices"));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(int id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void updateBook(int id, Book updatedBook) {
        books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .ifPresent(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                });
    }

    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }
}