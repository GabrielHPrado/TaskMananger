package com.example.demomvc.service;

import java.util.List;
import com.example.demomvc.entity.Tarefa;

public interface TarefaService {
    Tarefa salvar(Tarefa tarefa);  // Alterado para retornar Tarefa
    Tarefa editar(Tarefa tarefa);  // Alterado para retornar Tarefa
    void excluir(Long id);
    Tarefa buscarPorId(Long id);
    List<Tarefa> buscaTodos();
}