package com.example.todoapp.controller;

import com.example.todoapp.model.Todo;
import com.example.todoapp.repository.TodoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TodoController {

    private final TodoRepository repo;

    public TodoController(TodoRepository repo) {
        this.repo = repo;
    }

    // Home page - show all todos
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("todos", repo.findAll());
        model.addAttribute("newTodo", new Todo());
        return "index";
    }

    // Add a new todo
    @PostMapping("/add")
    public String addTodo(@ModelAttribute Todo newTodo) {
        if (newTodo.getTitle() != null && !newTodo.getTitle().trim().isEmpty()) {
            repo.save(newTodo);
        }
        return "redirect:/";
    }

    // Delete a todo
    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }

    // Mark a single todo as completed
    @GetMapping("/complete/{id}")
    public String completeTodo(@PathVariable Long id) {
        Todo todo = repo.findById(id).orElse(null);
        if (todo != null) {
            todo.setCompleted(true);
            repo.save(todo);
        }
        return "redirect:/";
    }

    // Mark all todos as completed
    @GetMapping("/complete-all")
    public String completeAll() {
        List<Todo> todos = repo.findAll();
        todos.forEach(todo -> todo.setCompleted(true));
        repo.saveAll(todos);
        return "redirect:/";
    }

    // Edit a todo
    @PostMapping("/edit/{id}")
    public String editTodo(@PathVariable Long id, @RequestParam String title) {
        Todo todo = repo.findById(id).orElse(null);
        if (todo != null && !title.trim().isEmpty()) {
            todo.setTitle(title);
            repo.save(todo);
        }
        return "redirect:/";
    }
}
