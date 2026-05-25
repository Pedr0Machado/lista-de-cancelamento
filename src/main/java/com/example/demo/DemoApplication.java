package com.example.demo;

import com.example.demo.model.Agendamento;
import com.example.demo.repository.AgendamentoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.time.LocalDateTime;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner start(AgendamentoRepository repo) {
        return args -> {
            Agendamento a1 = new Agendamento();
            a1.setPacienteNome("João Silva");
            a1.setPacienteTelefone("41999998888");
            a1.setDataHora(LocalDateTime.now().plusDays(1));
            a1.setAtivo(true);
            repo.save(a1);
            
            System.out.println("=> Paciente de teste cadastrado com sucesso!");
        };
    }
}