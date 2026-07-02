package org.example.template_sof3062.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.template_sof3062.entity.Todo;
import org.example.template_sof3062.repository.TodoRepository;
import org.example.template_sof3062.service.TodoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements TodoService {

    private final TodoRepository todoRepository;

    @Override
    public List<Todo> findAll() {
        return todoRepository.findAll();
    }

    @Override
    public Todo findById(Long id) {
        return todoRepository.findById(id).orElse(null);
    }

    @Override
    public Todo add(Todo todo) {
        return null;
    }

    @Override
    public Todo update(Todo todo, Long id) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
