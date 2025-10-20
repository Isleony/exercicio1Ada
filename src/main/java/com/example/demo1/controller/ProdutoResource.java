package com.example.demo1.controller;

import com.example.demo1.model.Produto;
import com.example.demo1.service.ProdutoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController // ESSENCIAL: Diz ao Spring que é um controlador REST
@RequestMapping("/produtos") // ESSENCIAL: Mapeia o caminho base
public class ProdutoResource {

    private final ProdutoService produtoService;

    public ProdutoResource(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping // ESSENCIAL: Mapeia requisições GET para este método
    public List<Produto> listarProdutos() {
        return produtoService.listarProdutos();
    }
}