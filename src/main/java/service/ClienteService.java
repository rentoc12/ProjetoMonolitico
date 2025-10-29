package service;

import java.util.List;
import javax.ejb.Stateless;
import javax.inject.Inject;
import domain.Cliente;
import repository.ClienteRepository;

@Stateless
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    // Salvar novo cliente
    public void salvarCliente(Cliente cliente) {
        clienteRepository.adicionar(cliente);
    }

    // Editar cliente existente
    public void editarCliente(Cliente cliente) {
        if (cliente == null || cliente.getId() == null) {
            throw new IllegalArgumentException("Cliente inválido para edição!");
        }
        clienteRepository.editar(cliente);
    }

    // Remover cliente por ID
    public void removerCliente(Long id) {
        Cliente cliente = clienteRepository.buscarPorId(id);
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não encontrado para remoção!");
        }
        clienteRepository.remover(id);
    }

    public List<Cliente> buscarTodosClientes() {
        return clienteRepository.buscarTodos();
    }
}
