package com.example.demo1.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// @Data: Gera automaticamente getters, setters, toString(), equals() e hashCode()
@Data
// @NoArgsConstructor: Gera um construtor sem argumentos (necessário para o Jackson/JSON)
@NoArgsConstructor
// @AllArgsConstructor: Gera um construtor com todos os argumentos
@AllArgsConstructor
public class Produto {

    private Long id;
    private String nome;
    private Double preco;


    public Produto(String notebook, double v) {
    }
}