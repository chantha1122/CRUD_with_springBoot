package org.example.crud.repository;

import org.apache.ibatis.annotations.*;
import org.example.crud.model.dto.request.AuthorRequest;
import org.example.crud.model.entity.Author;

import java.util.List;
@Mapper
public interface AuthorRepo {
    @Select("""
    SELECT * FROM authors
    """)
    @Results(id="AuthorMapper", value = {
            @Result(column = "author_id", property = "authorId"),
            @Result(column = "author_name", property = "authorName"),
            @Result(column = "gender", property = "gender")
    })
    List<Author> getAllAuthors();

    @Select("""
    INSERT INTO authors(author_name,gender) VALUES (#{req.authorName},#{req.gender}) returning *
""")
    @ResultMap("AuthorMapper")
    Author addAuthor(@Param("req")AuthorRequest authorRequest);

    @Select("""
    UPDATE authors set author_name=#{req.authorName},gender=#{req.gender} WHERE author_id=#{author_id} returning *
""")
    @ResultMap("AuthorMapper")
    Author updateAuthor(@Param("req") AuthorRequest authorRequest,@Param("author_id") Long authorId);

    @Select("""
    DELETE FROM authors where author_id = #{author_id} returning *
    """)
    @ResultMap("AuthorMapper")
    Author deleteAuthor(@Param("author_id") Long authorId);

    @Select("""
    select * from authors where author_id = #{author_id}
    """)
    @ResultMap("AuthorMapper")
    Author getAuthorById(@Param("author_id") Long authorId);
}
