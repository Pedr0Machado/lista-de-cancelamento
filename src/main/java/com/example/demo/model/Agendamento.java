package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Agendamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String pacienteNome;
    private String pacienteTelefone;
    private LocalDateTime dataHora;
    private boolean ativo = true; 
}