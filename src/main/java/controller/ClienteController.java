package controller;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;

import domain.Cliente;
import service.ClienteService;

@Named
@ViewScoped
public class ClienteController implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private ClienteService clienteService;

    private Cliente clienteSelecionado;
    private List<Cliente> clientes;

    private long proximoCodigo = 1; // contador simples para códigos

    @PostConstruct
    public void init() {
        clienteSelecionado = new Cliente();
        try {
            // busca clientes do banco; se falhar, inicializa lista vazia
            clientes = clienteService.buscarTodosClientes();
            // opcional: calcula próximo código com base na lista existente
            if (!clientes.isEmpty()) {
                proximoCodigo = clientes.stream()
                                        .mapToLong(c -> c.getCodigo() != null ? c.getCodigo() : 0)
                                        .max()
                                        .getAsLong() + 1;
            }
        } catch (Exception e) {
            clientes = new ArrayList<>();
            System.err.println("Erro ao inicializar clientes: " + e.getMessage());
        }
    }

    // Salvar cliente novo
    public void salvar() {
        try {
            if (clienteSelecionado.getCodigo() == null) {
                clienteSelecionado.setCodigo(proximoCodigo++);
            }
            clienteService.salvarCliente(clienteSelecionado);
            atualizarLista();
            limpar();
            mostrarMensagem("Sucesso", "Cliente salvo com sucesso!", FacesMessage.SEVERITY_INFO);
        } catch (Exception e) {
            mostrarMensagem("Erro", e.getMessage(), FacesMessage.SEVERITY_ERROR);
        }
    }

    // Editar cliente existente
    public void editar() {
        try {
            clienteService.editarCliente(clienteSelecionado);
            atualizarLista();
            limpar();
            mostrarMensagem("Sucesso", "Cliente atualizado com sucesso!", FacesMessage.SEVERITY_INFO);
        } catch (Exception e) {
            mostrarMensagem("Erro", e.getMessage(), FacesMessage.SEVERITY_ERROR);
        }
    }

    // Salvar ou editar, dependendo se tem código/id
    public void salvarOuEditar() {
        if (clienteSelecionado.getId() == null) {
            salvar();
        } else {
            editar();
        }
    }

    // Remover cliente
    public void remover(Cliente c) {
        try {
            clienteService.removerCliente(c.getId());
            atualizarLista();
            mostrarMensagem("Sucesso", "Cliente removido com sucesso!", FacesMessage.SEVERITY_INFO);
        } catch (Exception e) {
            mostrarMensagem("Erro", e.getMessage(), FacesMessage.SEVERITY_ERROR);
        }
    }

    // Selecionar cliente para edição
    public void selecionarCliente(Cliente c) {
        this.clienteSelecionado = new Cliente();
        clienteSelecionado.setId(c.getId());
        clienteSelecionado.setCodigo(c.getCodigo());
        clienteSelecionado.setNome(c.getNome());
        clienteSelecionado.setCpf(c.getCpf());
        clienteSelecionado.setTelefone(c.getTelefone());
        clienteSelecionado.setCidade(c.getCidade());
        clienteSelecionado.setBairro(c.getBairro());
    }

    // Limpar formulário
    public void limpar() {
        clienteSelecionado = new Cliente();
    }

    // Atualiza lista de clientes
    private void atualizarLista() {
        try {
            clientes = clienteService.buscarTodosClientes();
        } catch (Exception e) {
            clientes = new ArrayList<>();
            System.err.println("Erro ao atualizar lista de clientes: " + e.getMessage());
        }
    }

    // Exibir mensagem no JSF
    private void mostrarMensagem(String resumo, String detalhe, FacesMessage.Severity severidade) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severidade, resumo, detalhe));
    }

    // Getters e Setters
    public Cliente getClienteSelecionado() {
        return clienteSelecionado;
    }

    public void setClienteSelecionado(Cliente clienteSelecionado) {
        this.clienteSelecionado = clienteSelecionado;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }
}
