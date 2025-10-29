package service;

import java.util.List;

import javax.ejb.Stateless;
import javax.inject.Inject;

import domain.Produto;
import repository.ProdutoRepository;

@Stateless
public class ProdutoService {
	
	@Inject
	private ProdutoRepository produtoRepository;
	
	//Adiciona novo cliente
	public void adicionar(Produto produto) {
		produtoRepository.adicionar(produto);
	}
	
	//Edita cliente
	public void editar(Produto produto) {
		if(produto == null || produto.getId() == null) {
			throw new IllegalArgumentException("Produto inválido, tente novamente");
		}
		produtoRepository.editar(produto);
	}
	
	//Remove Cliente
	public void remover(Long codigo) {
		Produto produto = produtoRepository.buscarPorCodigo(codigo);
		if(produto == null) {
			throw new IllegalArgumentException("Produto não encontrado");
		}
		produtoRepository.remover(codigo);
	}
	
	//Lista todos os clientes
	public List<Produto> buscarTodosProdutos(){
		return produtoRepository.buscarTodos();
	}
}
