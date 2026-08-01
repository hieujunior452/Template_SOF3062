package org.example.template_sof3062.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.template_sof3062.entity.Todo;
import org.example.template_sof3062.exception.CustomResourceNotFoundException;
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
        return todoRepository.findById(id).orElseThrow(() -> new CustomResourceNotFoundException("Todo not found fot thí id: " + id));
    }

    @Override
    public Todo add(Todo todo) {
        return todoRepository.save(todo);
    }

    @Override
    public Todo update(Todo todo, Long id) {
        Todo existing = todoRepository.findById(id).orElseThrow(() -> new CustomResourceNotFoundException("Todo not found"));

        if (existing == null) return null;

        if (todo.getTitle() != null)
            existing.setTitle(todo.getTitle());

        if (todo.getDescription() != null)
            existing.setDescription(todo.getDescription());

        existing.setCompleted(todo.isCompleted());

        return todoRepository.save(existing);
    }

    @Override
    public Todo delete(Long id) {
        Todo deletedTodo = findById(id);

        if (deletedTodo != null) {

            todoRepository.deleteById(id);
        }
        return deletedTodo;
    }
}
