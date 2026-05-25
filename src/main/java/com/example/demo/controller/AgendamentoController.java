package com.example.demo.controller;

import com.example.demo.model.Agendamento;
import com.example.demo.service.AgendamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agendamentos") // Endereço principal do seu sistema
public class AgendamentoController {

    @Autowired
    private AgendamentoService service;

    // Rota para listar todos os agendamentos: http://localhost:8080/api/agendamentos
    @GetMapping
    public List<Agendamento> listar() {
        return service.listarTodos();
    }

    // Rota para cadastrar um novo paciente
    @PostMapping
    public Agendamento cadastrar(@RequestBody Agendamento agendamento) {
        return service.salvar(agendamento);
    }

    // Rota para DESMARCAR: http://localhost:8080/api/agendamentos/1/cancelar
    @GetMapping("/{id}/cancelar")
    public String cancelar(@PathVariable Long id) {
        service.cancelarAgendamento(id);
        return "Agendamento desmarcado com sucesso! Mensagens enviadas no console.";
    }
}