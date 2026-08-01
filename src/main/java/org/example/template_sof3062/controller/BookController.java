package org.example.template_sof3062.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.template_sof3062.dto.BookRequest;
import org.example.template_sof3062.dto.BookResponse;
import org.example.template_sof3062.entity.Todo;
import org.example.template_sof3062.repository.BookRepository;
import org.example.template_sof3062.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookResponse>> findAll() {
        return ResponseEntity.ok(bookService.findAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<BookResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.findById(id));
    }

    @PostMapping
    public ResponseEntity<BookResponse> addTodo(@RequestBody BookRequest bookRequest) {
        BookResponse createdBook = bookService.add(bookRequest);
        return ResponseEntity.created(null).body(createdBook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBook(@RequestBody BookRequest bookRequest, @PathVariable Long id) {
        BookResponse updatedBook = bookService.update(bookRequest, id);
        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
