package org.example.template_sof3062.controller;

import lombok.RequiredArgsConstructor;
import org.example.template_sof3062.entity.Todo;
import org.example.template_sof3062.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    @GetMapping
    public List<Todo> getAllTodos() {
        return todoService.findAll();
    }

    @GetMapping("/{id}")
    public Todo getById(@PathVariable Long id) {
        return todoService.findById(id);
    }

    @PostMapping
    public Todo addTodo(@RequestBody Todo todo) {
        return todoService.add(todo);
    }
    @PutMapping("/{id}")
    public Todo updateTodo(@RequestBody Todo todo, @PathVariable long id) {
        return todoService.update(todo, id);
    }
    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable long id) {
         todoService.delete(id);
    }
}
