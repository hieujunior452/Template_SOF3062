package org.example.template_sof3062.controller;

import lombok.RequiredArgsConstructor;
import org.example.template_sof3062.entity.Todo;
import org.example.template_sof3062.service.TodoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    @GetMapping
    public ResponseEntity<List<Todo>> getAllTodos() {
        List<Todo> todos = todoService.findAll();
        if (todos.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(todos);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Todo> getById(@PathVariable Long id) {
        Todo todo = todoService.findById(id);
        if (todo == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(todo);
        }
    }

    @PostMapping
    public ResponseEntity<Todo> addTodo(@RequestBody Todo todo) {
        Todo createdTodo = todoService.add(todo);
        return ResponseEntity.status(201).body(createdTodo);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Todo> updateTodo(@RequestBody Todo todo, @PathVariable long id) {
        Todo updatedTodo = todoService.update(todo, id);
        if (updatedTodo == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(updatedTodo);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable long id) {
        todoService.delete(id);
        return ResponseEntity.ok().build();
    }
}
