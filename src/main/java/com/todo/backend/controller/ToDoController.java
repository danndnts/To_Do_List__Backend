package com.todo.backend.controller;

import com.todo.backend.model.ToDo;
import com.todo.backend.service.ToDoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Endpoints protegidos. Só acessa se tiver token válido.
// Controla chamadas da API e delega trabalho ao service.

@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*")  // para permitir o front futuramente
public class ToDoController {

    private final ToDoService service;

    public ToDoController(ToDoService service) {
        this.service = service;
    }

    @GetMapping
    public List<ToDo> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ToDo buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ToDo criar(@RequestBody ToDo todo) {
        return service.criar(todo);
    }

    @PutMapping("/{id}")
    public ToDo atualizar(@PathVariable Long id, @RequestBody ToDo todo) {
        return service.atualizar(id, todo);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
