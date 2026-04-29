package org.example.crud.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.crud.model.dto.request.BookRequest;
import org.example.crud.model.entity.Author;
import org.example.crud.model.entity.Book;
import org.example.crud.repository.AuthorRepo;
import org.example.crud.repository.BookCategoryRepo;
import org.example.crud.repository.BookRepo;
import org.example.crud.service.BookService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepo bookRepo;
    private final BookCategoryRepo bookCategoryRepo;
    @Override
    public List<Book> getAllBook(int page, int size) {
         int offset = (page - 1) * size;
        return bookRepo.getAllBook(offset,size) ;
    }

    @Override
    public Book addBook(BookRequest bookRequest) {
        Book book = new Book();
        BeanUtils.copyProperties(bookRequest,book);
        Author author = new Author();
        author.setAuthorId(bookRequest.getAuthorId());
        book.setAuthor(author);

        Book savedBook = bookRepo.addBook(book);

        if(bookRequest.getCategoryId()!=null){
            for(Long categoryId: bookRequest.getCategoryId()){
                bookCategoryRepo.insertBookCategory(savedBook.getBookId(), categoryId);
            }
        }
        return bookRepo.getBookById((int) savedBook.getBookId());
    }

    @Override
    public Book updateBook(long bookId, BookRequest bookRequest) {
//        update book
        Book book = new Book();
        BeanUtils.copyProperties(bookRequest,book);
        Author author = new Author();
        author.setAuthorId(bookRequest.getAuthorId());
        book.setAuthor(author);

        bookRepo.updateBook(bookId,bookRequest);

//        delete old category
        bookCategoryRepo.deleteByBookId(Long.valueOf(bookId));
//insert new category
        if(bookRequest.getCategoryId()!=null){
            for(Long categoryId: bookRequest.getCategoryId()){
                bookCategoryRepo.insertBookCategory((long) bookId, categoryId);
            }
        }
//        return bookRepo.updateBook(bookId,bookRequest);
        return bookRepo.getBookById(bookId);
    }

    @Override
    public Book deleteBook(long bookId) {
//        get full book with category
        Book book = bookRepo.getBookById(bookId);
//        delete category first
        bookCategoryRepo.deleteByBookId((long) bookId);
//        delete the book
        bookRepo.deleteBook(bookId);
//        return previously fetch book
        return book;
    }
}
