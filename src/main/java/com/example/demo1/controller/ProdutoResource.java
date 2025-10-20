package com.example.demo1.controller;

import com.example.demo1.model.Produto;
import com.example.demo1.service.ProdutoService;
import org.springframework.data.domain.Page; // NOVO: Tipo de retorno paginado
import org.springframework.data.domain.Pageable; // NOVO: Objeto de paginação
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produtos")
public class ProdutoResource {

    private final ProdutoService produtoService;

    public ProdutoResource(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // Método Paginado
    @GetMapping
    // O Spring Boot resolve Pageable automaticamente a partir dos parâmetros da URL
    public Page<Produto> listarProdutos(Pageable pageable) {
        return produtoService.listarProdutosPaginado(pageable);
    }
}