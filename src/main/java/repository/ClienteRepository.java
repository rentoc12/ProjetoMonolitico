package repository;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import domain.Cliente;

@Stateless
public class ClienteRepository {

    @PersistenceContext(unitName = "VendasPU")
    private EntityManager em;

    // Adicionar novo cliente
    public void adicionar(Cliente cliente) {
        em.persist(cliente);
    }

    // Editar cliente existente
    public void editar(Cliente cliente) {
        em.merge(cliente);
    }

    // Remover cliente pelo ID
    public void remover(Long id) {
        Cliente cliente = em.find(Cliente.class, id);
        if (cliente != null) {
            em.remove(cliente);
        }
    }

    // Buscar todos os clientes
    public List<Cliente> buscarTodos() {
        return em.createQuery("SELECT c FROM Cliente c", Cliente.class)
                 .getResultList();
    }

    // Buscar cliente por CPF ou código
    public Cliente buscarPorCpf(String cpf, String codigo) {
        TypedQuery<Cliente> query = em.createQuery(
            "SELECT c FROM Cliente c WHERE c.cpf = :cpf OR c.codigo = :codigo", 
            Cliente.class
        );
        query.setParameter("cpf", cpf);
        query.setParameter("codigo", codigo);

        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    // Buscar cliente por ID
    public Cliente buscarPorId(Long long1) {
        return em.find(Cliente.class, long1);
    }
}
