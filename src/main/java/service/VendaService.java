package service;

import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;


import domain.Venda;
import repository.VendaRepository;

@Stateless
public class VendaService {

	@Inject
	private VendaRepository vendaRepository;
	
	//Adiciona nova venda
	public void adicionar(Venda venda) {
		vendaRepository.adicionar(venda);
	}
	
	//Edita venda
	public void editar(Venda venda) {
		if(venda == null || venda.getId() == null) {
			throw new IllegalArgumentException("Venda inválida, tente novamente");
		}
		vendaRepository.editar(venda);
	}
	
	//Remove venda
	public void remover(Long codigo) {
		Venda venda = vendaRepository.buscarPorCodigo(codigo);
		if(venda == null) {
			throw new IllegalArgumentException("Venda não encontrada");
		}
		vendaRepository.remover(codigo);
	}
	
	//Lista todos as vendas
	public List<Venda> buscarTodasVendas(){
		return vendaRepository.buscarTodas();
	}
}
