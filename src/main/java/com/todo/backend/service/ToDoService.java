package com.todo.backend.service;

import com.todo.backend.model.ToDo;
import com.todo.backend.repository.ToDoRepository;
import org.springframework.stereotype.Service;


import java.util.List;

// Lógica de negócio da aplicação.
// É chamado pelo controller e usa o repository para acessar o banco.

@Service
public class ToDoService{
    private final ToDoRepository repository;

    public ToDoService (ToDoRepository repository) {
        this.repository = repository;
    }

    public List<ToDo> listarTodos() {
        return repository.findAll();
    }

    public ToDo criar(ToDo todo) {
        return repository.save(todo);
    }

    public ToDo atualizar(Long id, ToDo novo) {
        ToDo existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));

        existente.setDescricao(novo.getDescricao());
        existente.setFeito(novo.isFeito());

        return repository.save(existente);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public ToDo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
    }

}
