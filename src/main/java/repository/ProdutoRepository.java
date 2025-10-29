package repository;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import domain.Cliente;
import domain.Produto;

@Stateless
public class ProdutoRepository {
	
	@PersistenceContext(unitName = "VendasPU")
	private EntityManager em;

	public void adicionar(Produto produto) {
		em.persist(produto);
	}
	
	public void editar(Produto produto) {
		em.merge(produto);
	}
	
	public void remover(Long codigo) {
		Produto produto = em.find(Produto.class, codigo);
		if(produto != null);
		em.remove(produto);
	}

	public List<Produto> buscarTodos() {
		return em.createQuery("SELECT c FROM Cliente c", Produto.class)
                .getResultList();

	}
	
	 // Buscar cliente por ID
    public Produto buscarPorCodigo(Long codigo) {
        return em.find(Produto.class, codigo);
    }

}
