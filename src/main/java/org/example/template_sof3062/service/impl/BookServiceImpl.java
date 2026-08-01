package org.example.template_sof3062.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.template_sof3062.dto.BookRequest;
import org.example.template_sof3062.dto.BookResponse;
import org.example.template_sof3062.entity.Book;
import org.example.template_sof3062.exception.CustomResourceNotFoundException;
import org.example.template_sof3062.repository.BookRepository;
import org.example.template_sof3062.service.BookService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<BookResponse> findAll() {
        return bookRepository.findAll().stream().map(book -> modelMapper.map(book, BookResponse.class)).toList();
    }

    @Override
    public BookResponse findById(Long id) {
        return bookRepository.findById(id)
                .map(book -> modelMapper.map(book, BookResponse.class))
                .orElseThrow(() -> new CustomResourceNotFoundException("Book not found for this id: " + id));
    }

    @Override
    public BookResponse add(BookRequest bookRequest) {
        Book books = modelMapper.map(bookRequest, Book.class);
        books.setIsbn(generateIsbn());
        bookRepository.save(books);
        return modelMapper.map(books, BookResponse.class);
    }

    private String generateIsbn(){
        return "ISBN+" + UUID.randomUUID().toString().substring(0, 13);
    }

    @Override
    public BookResponse update(BookRequest bookRequest, Long id) {
        return bookRepository.findById(id)
                .map(b-> {
                    if (bookRequest.getTitle() != null) b.setTitle(bookRequest.getTitle());
                    if (bookRequest.getAuthor() != null) b.setAuthor(bookRequest.getAuthor());
                    if (bookRequest.getPrice() != 0) b.setPrice(bookRequest.getPrice());

                    bookRepository.save(b);
                    return modelMapper.map(b, BookResponse.class);
                })
                .orElseThrow(() -> new CustomResourceNotFoundException("Book not found for this id: " + id));
    }

    @Override
    public void delete(Long id) {
        bookRepository.deleteById(id);
    }
}
