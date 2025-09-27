package com.aasencio.Repository;

import com.aasencio.models.Medico;
import jakarta.persistence.EntityManager;
import java.util.List;

public class MedicoRepository {
    private EntityManager em;

    public MedicoRepository(EntityManager em) {
        this.em = em;
    }


    public void guardar(Medico medico) {
        em.getTransaction().begin();
        em.persist(medico);
        em.getTransaction().commit();
    }


    public Medico actualizar(Medico medico) {
        em.getTransaction().begin();
        Medico actualizado = em.merge(medico);
        em.getTransaction().commit();
        return actualizado;
    }

    public void eliminar(Medico medico) {
        em.getTransaction().begin();
        em.remove(em.contains(medico) ? medico : em.merge(medico));
        em.getTransaction().commit();
    }

    public Medico buscarPorId(Long id) {
        return em.find(Medico.class, id);
    }


    public List<Medico> listarTodos() {
        return em.createQuery("SELECT m FROM Medico m", Medico.class)
                .getResultList();
    }
}
