package org.example.crud.service;

import org.example.crud.model.dto.request.AuthorRequest;
import org.example.crud.model.entity.Author;

import java.util.List;

public interface AuthorService {
    List<Author> getAllAuthors();


    Author addAuthor(AuthorRequest authorRequest);


    Author updateAuthor(AuthorRequest authorRequest,Long authorId);

    Author deleteAuthor(Long authorId);

    Author getAuthorById(Long authorId);
}
