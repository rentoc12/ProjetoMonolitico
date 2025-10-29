package repository;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import domain.Venda;

@Stateless
public class VendaRepository {

	@PersistenceContext(unitName = "VendasPU")
	private EntityManager em;

	public void adicionar(Venda venda) {
		em.persist(venda);
	}
	
	public void editar(Venda venda) {
		em.merge(venda);
	}
	
	public void remover(Long codigo) {
		Venda venda = em.find(Venda.class, codigo);
		if(venda != null);
		em.remove(venda);
	}

	public List<Venda> buscarTodas() {
		return em.createQuery("SELECT c FROM Cliente c", Venda.class)
                .getResultList();

	}
	
	 // Buscar cliente por ID
    public Venda buscarPorCodigo(Long codigo) {
        return em.find(Venda.class, codigo);
    }

}
