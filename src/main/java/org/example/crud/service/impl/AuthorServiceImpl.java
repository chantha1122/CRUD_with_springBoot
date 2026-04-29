package org.example.crud.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.crud.model.dto.request.AuthorRequest;
import org.example.crud.model.entity.Author;
import org.example.crud.repository.AuthorRepo;
import org.example.crud.service.AuthorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepo authorRepo;

    @Override
    public List<Author> getAllAuthors() {
        return authorRepo.getAllAuthors();
    }

    @Override
    public Author addAuthor(AuthorRequest authorRequest) {
        return authorRepo.addAuthor(authorRequest);
    }

    @Override
    public Author updateAuthor(AuthorRequest authorRequest,Long authorId) {
        return authorRepo.updateAuthor(authorRequest,authorId);
    }

    @Override
    public Author deleteAuthor(Long authorId) {
        return authorRepo.deleteAuthor(authorId);
    }

    @Override
    public Author getAuthorById(Long authorId) {
        return authorRepo.getAuthorById(authorId);
    }


}
