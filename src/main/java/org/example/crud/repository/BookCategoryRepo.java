package org.example.crud.repository;

import org.apache.ibatis.annotations.*;
import org.example.crud.model.entity.Book;
import org.example.crud.model.entity.Category;

import java.util.List;

@Mapper
public interface BookCategoryRepo {
    @Select("""
    SELECT c.category_id,c.category_name 
    FROM book_category bc 
        INNER JOIN categories c 
            ON bc.category_id= c.category_id
            WHERE book_id = #{bookId}
    """)
    @Results(id = "BookCategoryMapper", value = {
            @Result(property = "categoryId",column = "category_id"),
            @Result(property = "categoryName",column = "category_name"),
            @Result(property = "bookId",column = "book_id")
    })
    List<Category> getAllCategoryByBookId(long bookId);

    @Insert("""
    INSERT INTO book_category(book_id,category_id) VALUES (#{bookId},#{categoryId}) returning *
    """)
    @ResultMap("BookCategoryMapper")
    void insertBookCategory(long bookId, long categoryId);

    @Select("""
    DELETE FROM book_category   where book_id= #{bookId}
    """)
    @ResultMap("BookCategoryMapper")
    void deleteByBookId(long bookId);
}
