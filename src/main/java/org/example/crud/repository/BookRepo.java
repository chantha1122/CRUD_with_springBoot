package org.example.crud.repository;

import org.apache.ibatis.annotations.*;
import org.example.crud.model.dto.request.BookRequest;
import org.example.crud.model.entity.Book;

import java.util.List;

@Mapper
public interface BookRepo {
    @Select("""
    select * from books offset #{offset} limit #{size}
    """)
    @Results(id = "BookMapper",value = {
            @Result(column = "book_id",property = "bookId"),
            @Result(column = "title",property = "title"),
            @Result(column = "published_date",property = "publishedDate"),
            @Result(column = "category_id",property = "categoryId"),
            @Result(column = "category_name",property = "categoryName"),
            @Result(column = "author_id",property = "author",
                    one=@One(select = "org.example.crud.repository.AuthorRepo.getAuthorById")),
            @Result(column = "book_id",property = "categories",
                    many = @Many(select = "org.example.crud.repository.BookCategoryRepo.getAllCategoryByBookId"))

    })
    List<Book> getAllBook(int offset, int size);

    @Select("""
    INSERT INTO books (title,published_date,author_id) 
    VALUES (#{title},#{publishedDate},#{author.authorId}) RETURNING *
    """)
    @ResultMap("BookMapper")
    Book addBook( Book book);

    @Select("""
    UPDATE books 
    SET title= #{req.title},published_date=#{req.publishedDate},author_id=#{req.authorId} 
    WHERE book_id = #{bookId} returning *
    """)
    @ResultMap("BookMapper")
    Book updateBook(@Param("bookId") long bookId,@Param("req") BookRequest bookRequest);

    @Select("""
    SELECT * FROM books WHERE book_id = #{bookId}
    """)
    @ResultMap("BookMapper")
    Book getBookById(long bookId);

    @Select("""
    DELETE FROM books WHERE book_id = #{bookId} returning *
    """)
    @ResultMap("BookMapper")
    Book deleteBook(long bookId);
}
