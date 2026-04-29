package org.example.crud.controller;

import lombok.RequiredArgsConstructor;
import org.example.crud.model.dto.request.BookRequest;
import org.example.crud.model.dto.response.ApiResponse;
import org.example.crud.model.entity.Book;
import org.example.crud.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/books")
public class BookController {
    private final BookService bookService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Book>>> getAllBooks(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        List<Book> books= bookService.getAllBook(page,size);
        return ResponseEntity.status(HttpStatus.OK).body(
                new ApiResponse<>(
                        "get all book is successfully",
                        books,
                        HttpStatus.CREATED.value(),
                        LocalDateTime.now()
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Book>> addBook(@RequestBody BookRequest bookRequest) {
        Book book = bookService.addBook(bookRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(
                     "create book is successfully" ,
                     book,
                     HttpStatus.CREATED.value(),
                     LocalDateTime.now()
                )
        );
    }

    @PutMapping("/{book_id}")
    public ResponseEntity<ApiResponse<Book>> updateBook(@PathVariable("book_id") long bookId,
                                                        @RequestBody BookRequest bookRequest) {
        Book book = bookService.updateBook(bookId,bookRequest);
        return ResponseEntity.status(HttpStatus.OK).body(
                new ApiResponse<>(
                        "update book is successfully",
                        book,
                        HttpStatus.CREATED.value(),
                        LocalDateTime.now()
                )
        );
    }
    @DeleteMapping("/{book_id}")
    public ResponseEntity<ApiResponse<Book>> deleteBook(@PathVariable("book_id") long bookId) {
        Book book = bookService.deleteBook(bookId);
        return ResponseEntity.status(HttpStatus.OK).body(
                new ApiResponse<>(
                      "delete book is successfully",
                      book,
                      HttpStatus.CREATED.value(),
                      LocalDateTime.now()
                )
        );
    }

}
