package com.example.demo.service;

import com.example.demo.model.Agendamento;
import com.example.demo.repository.AgendamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendamentoService {

    @Autowired
    private AgendamentoRepository repository;

    // Método para listar todos os agendamentos do consultório
    public List<Agendamento> listarTodos() {
        return repository.findAll();
    }

    // Método para salvar um novo agendamento
    public Agendamento salvar(Agendamento agendamento) {
        return repository.save(agendamento);
    }

    // O método principal que você pediu: Desmarcar e Avisar
    public void cancelarAgendamento(Long id) {
        Agendamento agenda = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado!"));

        // Muda o status para falso (desmarcado)
        agenda.setAtivo(false);
        repository.save(agenda);

        // Chamamos os métodos de aviso
        enviarMensagemParaPaciente(agenda);
        enviarMensagemParaEscritorio(agenda);
    }

    private void enviarMensagemParaPaciente(Agendamento agenda) {
        System.out.println("--------------------------------------------------");
        System.out.println("NOTIFICAÇÃO WHATSAPP (PACIENTE): " + agenda.getPacienteNome());
        System.out.println("Mensagem: Sua sessão em " + agenda.getDataHora() + " foi cancelada.");
    }

    private void enviarMensagemParaEscritorio(Agendamento agenda) {
        System.out.println("NOTIFICAÇÃO INTERNA (ESCRITÓRIO):");
        System.out.println("Mensagem: Atenção, o horário de " + agenda.getDataHora() + " ficou vago!");
        System.out.println("--------------------------------------------------");
    }
}