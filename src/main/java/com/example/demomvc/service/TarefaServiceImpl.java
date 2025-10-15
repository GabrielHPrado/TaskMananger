package com.example.demomvc.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demomvc.dao.TarefaDao;
import com.example.demomvc.entity.Tarefa;

@Service
@Transactional
public class TarefaServiceImpl implements TarefaService {
    
    @Autowired
    private TarefaDao dao;

    @Override
    public Tarefa salvar(Tarefa tarefa) {
        dao.save(tarefa);
        return tarefa; // Retorna a tarefa salva com ID
    }

    @Override
    public Tarefa editar(Tarefa tarefa) {
        // Verifica se a tarefa existe
        Tarefa tarefaExistente = dao.findById(tarefa.getId());
        if (tarefaExistente == null) {
            throw new RuntimeException("Tarefa não encontrada para edição - ID: " + tarefa.getId());
        }
        dao.update(tarefa);
        return tarefa; // Retorna a tarefa atualizada
    }

    @Override
    public void excluir(Long id) {
        // Verifica se a tarefa existe
        Tarefa tarefa = dao.findById(id);
        if (tarefa == null) {
            throw new RuntimeException("Tarefa não encontrada para exclusão - ID: " + id);
        }
        dao.delete(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Tarefa buscarPorId(Long id) {
        Tarefa tarefa = dao.findById(id);
        if (tarefa == null) {
            throw new RuntimeException("Tarefa não encontrada - ID: " + id);
        }
        return tarefa;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarefa> buscaTodos() {
        return dao.findAll();
    }
}