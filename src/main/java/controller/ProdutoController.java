package controller;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;

import domain.Cliente;
import domain.Produto;
import service.ProdutoService;

@Named
@ViewScoped
public class ProdutoController implements Serializable{

	private static final long serialVersionUID = 1L;

	@Inject
	private ProdutoService produtoService;
	
    private Produto produtoSelecionado;
    private List<Produto> produto;
    
    private long proximoCodigo = 1;
    
    @PostConstruct
    public void iniciar() {
    	produtoSelecionado = new Produto();
    	
    	try {
            produto = produtoService.buscarTodosProdutos();
            if (!produto.isEmpty()) {
                proximoCodigo = produto.stream()
                                        .mapToLong(c -> c.getCodigo() != null ? c.getCodigo() : 0)
                                        .max()
                                        .getAsLong() + 1;
            }
        } catch (Exception e) {
            produto = new ArrayList<>();
            System.err.println("Erro ao inicializar clientes: " + e.getMessage());
        }
    }
    
    	// Salvar produto novo
    public void salvarProduto() {
    	try {
    		if(produtoSelecionado.getCodigo() == null) {
    			produtoSelecionado.setCodigo(proximoCodigo++);
    		}
    		produtoService.adicionar(produtoSelecionado);
    		atualizarLista();
    		mostrarMensagem("Sucesso", "Cliente salvo com sucesso!", FacesMessage.SEVERITY_INFO);
    	} catch(Exception e) {
    		mostrarMensagem("Erro", e.getMessage(), FacesMessage.SEVERITY_ERROR);
    	}
    }
    
    	// Editar produto existente
    public void editarProduto() {
    	try {
    		produtoService.editar(produtoSelecionado);
    		atualizarLista();
    		limpar();
    		mostrarMensagem("Sucesso", "Cliente atualizado com sucesso!", FacesMessage.SEVERITY_INFO);
    	} catch(Exception e) {
    		mostrarMensagem("Erro", e.getMessage(), FacesMessage.SEVERITY_ERROR);
    	}
    }
    
    	// Salvar ou editar, dependendo se tem código/id
    public void salvarEditarProduto() {
    	if(produtoSelecionado.getId() == null) {
    		salvarProduto();
    	} else {
    		editarProduto();
    	}
    }
 
    
    	// Remover produto
    public void remover(Produto p) {
    	try {
    		produtoService.remover(p.getCodigo());
    		atualizarLista();
    		mostrarMensagem("Sucesso", "Cliente removido com sucesso!", FacesMessage.SEVERITY_INFO);
    	} catch(Exception e) {
    		mostrarMensagem("Erro", e.getMessage(), FacesMessage.SEVERITY_ERROR);
    	}
    }
    

    	// Selecionar produto para edição    
    public void selecionarProduto(Produto p) {
    	this.produtoSelecionado = new Produto();
    	produtoSelecionado.setCodigo(p.getCodigo());
    	produtoSelecionado.setId(p.getId());
    	produtoSelecionado.setLote(p.getLote());
    	produtoSelecionado.setNome(p.getNome());
    	produtoSelecionado.setPreco(p.getPreco());
    }
    
    public void limpar() {
    	produtoSelecionado = new Produto();
    }
    
    public void atualizarLista() {
    	try {
    		produto = produtoService.buscarTodosProdutos();
    	} catch(Exception e) {
    		produto = new ArrayList<>();
    		System.err.println("Erro ao atualizar lista de clientes: " + e.getMessage());
    	}
    }
    
    // Exibir mensagem no JSF
    private void mostrarMensagem(String resumo, String detalhe, FacesMessage.Severity severidade) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severidade, resumo, detalhe));
    }

	public Produto getProdutoSelecionado() {
		return produtoSelecionado;
	}

	public void setProdutoSelecionado(Produto produtoSelecionado) {
		this.produtoSelecionado = produtoSelecionado;
	}

	public List<Produto> getProduto() {
		return produto;
	}

	public void setProduto(List<Produto> produto) {
		this.produto = produto;
	}
    
    
}
