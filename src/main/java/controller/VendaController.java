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

import domain.Venda;
import service.VendaService;

@Named
@ViewScoped
public class VendaController implements Serializable{

	private static final long serialVersionUID = -1898794228698382029L;

	@Inject
	private VendaService vendaService;
	
	private Venda vendaSelecionada;
	private List<Venda> venda;
	
	private long proximoCodigo = 1;
	
	@PostConstruct
	public void iniciar() {
		vendaSelecionada = new Venda();
		
		try {
            venda = vendaService.buscarTodasVendas();
            if (!venda.isEmpty()) {
                proximoCodigo = venda.stream()
                                        .mapToLong(c -> c.getCodigo() != null ? c.getCodigo() : 0)
                                        .max()
                                        .getAsLong() + 1;
            }
        } catch (Exception e) {
            venda = new ArrayList<>();
            System.err.println("Erro ao inicializar clientes: " + e.getMessage());
        }
	}
	
	 public void salvarVenda() {
	    	try {
	    		if(vendaSelecionada.getCodigo() == null) {
	    			vendaSelecionada.setCodigo(proximoCodigo++);
	    		}
	    		vendaService.adicionar(vendaSelecionada);
	    		atualizarLista();
	    		mostrarMensagem("Sucesso", "Venda salva com sucesso!", FacesMessage.SEVERITY_INFO);
	    	} catch(Exception e) {
	    		mostrarMensagem("Erro", e.getMessage(), FacesMessage.SEVERITY_ERROR);
	    	}
	    }
	    
	    	// Editar venda existente
	    public void editarVenda() {
	    	try {
	    		vendaService.editar(vendaSelecionada);
	    		atualizarLista();
	    		limpar();
	    		mostrarMensagem("Sucesso", "Cliente atualizado com sucesso!", FacesMessage.SEVERITY_INFO);
	    	} catch(Exception e) {
	    		mostrarMensagem("Erro", e.getMessage(), FacesMessage.SEVERITY_ERROR);
	    	}
	    }
	    
	    	// Salvar ou editar, dependendo se tem código/id
	    public void salvarEditarVenda() {
	    	if(vendaSelecionada.getId() == null) {
	    		salvarVenda();
	    	} else {
	    		editarVenda();
	    	}
	    }
	 
	    
	    	// Remover venda
	    public void remover(Venda v) {
	    	try {
	    		vendaService.remover(v.getCodigo());
	    		atualizarLista();
	    		mostrarMensagem("Sucesso", "Venda removida com sucesso!", FacesMessage.SEVERITY_INFO);
	    	} catch(Exception e) {
	    		mostrarMensagem("Erro", e.getMessage(), FacesMessage.SEVERITY_ERROR);
	    	}
	    }
	    

	    	// Selecionar venda para edição    
	    public void selecionarProduto(Venda v) {
	    	this.vendaSelecionada = new Venda();
	    	vendaSelecionada.setCodigo(v.getCodigo());
	    	vendaSelecionada.setId(v.getId());
	    	vendaSelecionada.setData(v.getData());
	    	vendaSelecionada.setNome(v.getNome());
	    	vendaSelecionada.setValor(v.getValor());
	    }
	    
	    public void limpar() {
	    	vendaSelecionada = new Venda();
	    }
	    
	    public void atualizarLista() {
	    	try {
	    		venda = vendaService.buscarTodasVendas();
	    	} catch(Exception e) {
	    		venda = new ArrayList<>();
	    		System.err.println("Erro ao atualizar lista de clientes: " + e.getMessage());
	    	}
	    }
	    
	    // Exibir mensagem no JSF
	    private void mostrarMensagem(String resumo, String detalhe, FacesMessage.Severity severidade) {
	        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severidade, resumo, detalhe));
	    }

		public Venda getVendaSelecionada() {
			return vendaSelecionada;
		}

		public void setVendaSelecionada(Venda vendaSelecionada) {
			this.vendaSelecionada = vendaSelecionada;
		}

		public List<Venda> getVenda() {
			return venda;
		}

		public void setVenda(List<Venda> venda) {
			this.venda = venda;
		}

	    
}
