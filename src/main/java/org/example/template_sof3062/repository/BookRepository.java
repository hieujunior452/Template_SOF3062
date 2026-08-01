package org.example.template_sof3062.repository;

import org.example.template_sof3062.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
