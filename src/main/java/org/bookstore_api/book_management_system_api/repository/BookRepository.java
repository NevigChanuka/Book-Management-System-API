package org.bookstore_api.book_management_system_api.repository;

import org.bookstore_api.book_management_system_api.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Integer> {

}
