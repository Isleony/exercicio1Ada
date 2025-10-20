package com.example.demo1.repository;

import com.example.demo1.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

// Adicionamos a entidade Produto e o tipo de ID (Long)
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    // O JpaRepository herda o método findAll(Pageable pageable) automaticamente.
}