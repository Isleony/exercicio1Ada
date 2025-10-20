package com.example.demo1.controller;

import com.example.demo1.model.Cliente;
import com.example.demo1.service.ClienteService; // <-- Importar o Service
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService; // <-- Injeta o Service

    public ClienteController(ClienteService clienteService) { // <-- Construtor com Service
        this.clienteService = clienteService;
    }

    // POST (Criação)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente criarCliente(@RequestBody Cliente cliente) {
        return clienteService.salvarCliente(cliente);
    }

    // GET (Listagem Paginada)
    @GetMapping
    public Page<Cliente> listarClientes(Pageable pageable) {
        return clienteService.listarClientes(pageable);
    }

    // GET (Busca por ID)
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        return clienteService.buscarClientePorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // PUT (Atualização)
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente) {
        if (!clienteService.buscarClientePorId(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        cliente.setId(id);
        return ResponseEntity.ok(clienteService.salvarCliente(cliente));
    }

    // DELETE (Exclusão)
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarCliente(@PathVariable Long id) {
        clienteService.deletarCliente(id);
    }
}