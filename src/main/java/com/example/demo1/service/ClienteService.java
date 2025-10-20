package com.example.demo1.service;

import com.example.demo1.model.Cliente;
import com.example.demo1.repository.ClienteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service // ESSENCIAL: Diz ao Spring que esta classe é um componente de serviço
public class ClienteService {

    private final ClienteRepository clienteRepository;

    // Injeta o Repository via construtor
    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    // CREATE / UPDATE
    public Cliente salvarCliente(Cliente cliente) {
        // Delega a persistência para o JpaRepository
        return clienteRepository.save(cliente);
    }

    // READ (Todos, com Paginação)
    public Page<Cliente> listarClientes(Pageable pageable) {
        return clienteRepository.findAll(pageable);
    }

    // READ (Por ID)
    public Optional<Cliente> buscarClientePorId(Long id) {
        return clienteRepository.findById(id);
    }

    // DELETE
    public void deletarCliente(Long id) {
        // Delega a exclusão para o JpaRepository
        clienteRepository.deleteById(id);
    }
}