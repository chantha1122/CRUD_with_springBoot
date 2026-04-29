package org.example.crud.service;

import org.example.crud.model.dto.request.BookRequest;
import org.example.crud.model.entity.Book;

import java.util.List;

public interface BookService {
    List<Book> getAllBook(int page, int size);

    Book addBook(BookRequest bookRequest);

    Book updateBook(long bookId, BookRequest bookRequest);

    Book deleteBook(long bookId);
}
