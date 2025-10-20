package com.example.demo1.service;

import com.example.demo1.model.Produto;
import com.example.demo1.repository.ProdutoRepository; // <-- 1. Nova Importação
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdutoService {

    // 2. Injete o Repository (o Spring Data implementa isso para você)
    private final ProdutoRepository produtoRepository;

    // 3. Construtor para Injeção de Dependência
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    // 4. Método de Listagem: Use o Repository para buscar TODOS os produtos
    // Este método agora lista TODOS do banco, sem paginação.
    public List<Produto> listarProdutos() {
        // Use findAll() do JpaRepository
        return produtoRepository.findAll();
    }

    // 5. Método de Paginação: Use o Repository para buscar produtos paginados
    // Este método delega a lógica de paginação e ordenação para o Spring Data JPA
    public Page<Produto> listarProdutosPaginado(Pageable pageable) {
        // Use findAll(Pageable) do JpaRepository
        return produtoRepository.findAll(pageable);
    }
}