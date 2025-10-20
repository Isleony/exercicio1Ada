package com.example.demo1.repository;

import com.example.demo1.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.time.LocalDateTime; // <-- ADICIONE ESTA LINHA!

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    // Método que estava causando o erro, pois precisava da importação:
    List<Cliente> findByDataCadastroAfter(LocalDateTime data);

    // ... o restante dos seus métodos ...
}