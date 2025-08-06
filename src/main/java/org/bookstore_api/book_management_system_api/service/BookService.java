package org.bookstore_api.book_management_system_api.service;

import org.bookstore_api.book_management_system_api.model.Book;
import org.bookstore_api.book_management_system_api.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(int id) {
        return bookRepository.findById(id);
    }

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public Book updateBook(int id, Book book) {
        return bookRepository.findById(id).map(b -> {
            b.setTitle(book.getTitle());
            b.setAuthor(book.getAuthor());
            b.setCategory(book.getCategory());
            b.setStudentName(book.getStudentName());
            return bookRepository.save(b);
        }).orElse(null);
    }

    public void deleteBook(int id) {
        bookRepository.deleteById(id);
    }


}
