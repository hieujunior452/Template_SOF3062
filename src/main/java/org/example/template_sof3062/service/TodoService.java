package org.example.template_sof3062.service;

import org.example.template_sof3062.entity.Todo;

import java.util.List;

public interface TodoService {
    List<Todo> findAll();
    Todo findById(Long id);
    Todo add(Todo todo);
    Todo update(Todo todo, Long id);
    Todo delete(Long id);
}
