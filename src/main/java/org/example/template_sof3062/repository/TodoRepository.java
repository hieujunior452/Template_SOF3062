package org.example.template_sof3062.repository;

import org.example.template_sof3062.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}
