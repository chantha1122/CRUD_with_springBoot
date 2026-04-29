package org.example.crud.controller;

import lombok.RequiredArgsConstructor;
import org.example.crud.model.dto.request.AuthorRequest;
import org.example.crud.model.dto.response.ApiResponse;
import org.example.crud.model.entity.Author;
import org.example.crud.service.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("api/v1/authors")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthorController {

    private  final AuthorService authorService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Author>>> getAllAuthors() {
        List<Author> authors = authorService.getAllAuthors();
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(
                        "get all successfully",
                        authors,HttpStatus.CREATED.value(),
                        LocalDateTime.now()
                )
        );
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Author>> addAuthors(@RequestBody AuthorRequest authorRequest) {
        Author authors = authorService.addAuthor(authorRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(
                     "add Author is success",authors,
                        HttpStatus.CREATED.value(),
                        LocalDateTime.now()

                )
        );
    }

    @PutMapping("/{author_id}")
    public ResponseEntity<ApiResponse<Author>> updateAuthors(@RequestBody AuthorRequest authorRequest,@PathVariable("author_id") Long authorId) {
        Author author = authorService.updateAuthor(authorRequest,authorId);
        if (author==null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(
                        "update Author is success",author,HttpStatus.CREATED.value(),
                        LocalDateTime.now()
                )
        );
    }
    @DeleteMapping("/{author_id}")
    public ResponseEntity<ApiResponse<Author>> deleteAuthors(@PathVariable("author_id") Long authorId) {
        Author author = authorService.deleteAuthor(authorId);
        if(author==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(
                        "delete Author is success",author,HttpStatus.CREATED.value(),
                        LocalDateTime.now()
                )
        );
        }

        @GetMapping("/{author_id}")
        public ResponseEntity<ApiResponse<Author>> getAuthorById(@PathVariable("author_id") Long authorId) {
            Author author = authorService.getAuthorById(authorId);
            if (author==null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(
                    new ApiResponse<>(
                            "get Author is success",author,HttpStatus.CREATED.value(),
                            LocalDateTime.now()
                    )
            );
        }


}
