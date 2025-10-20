package com.example.demo1.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime; // Nova importação

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
// [Se você implementou a Named Query, mantenha-a aqui]
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;
    private String telefone;

    // NOVO CAMPO: Data de Cadastro
    private LocalDateTime dataCadastro;

    // Opcional: Anotação para setar a data automaticamente na criação
    @PrePersist
    public void prePersist() {
        dataCadastro = LocalDateTime.now();
    }
}