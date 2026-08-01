package org.example.template_sof3062.service;

import org.example.template_sof3062.dto.BookRequest;
import org.example.template_sof3062.dto.BookResponse;
import org.example.template_sof3062.entity.Book;
import org.example.template_sof3062.entity.Todo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BookService {

    List<BookResponse> findAll();
    BookResponse findById(Long id);
    BookResponse add(BookRequest book);
    BookResponse update(BookRequest book, Long id);
    void delete(Long id);
}
