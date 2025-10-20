package com.example.demo1.service;

import com.example.demo1.model.Produto;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdutoService {

    public List<Produto> listarProdutos() {
        Produto notebook = new Produto(); // Construtor vazio
        notebook.setId(1L);
        notebook.setNome("Notebook");
        notebook.setPreco(4500.00);

        Produto mouse = new Produto(); // Construtor vazio
        mouse.setId(2L);
        mouse.setNome("Mouse");
        mouse.setPreco(80.00);

        return List.of(notebook, mouse);
    }
}