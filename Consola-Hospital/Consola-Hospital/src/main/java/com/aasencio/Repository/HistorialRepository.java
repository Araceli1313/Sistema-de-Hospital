package com.aasencio.Repository;

import com.aasencio.models.HistorialMedico;
import jakarta.persistence.EntityManager;

public class HistorialRepository {
    private EntityManager em;

    public HistorialRepository(EntityManager em) {
        this.em = em;
    }

    public void guardar(HistorialMedico historial) {
        em.getTransaction().begin();
        em.persist(historial);
        em.getTransaction().commit();
    }


    public HistorialMedico actualizar(HistorialMedico historial) {
        em.getTransaction().begin();
        HistorialMedico actualizado = em.merge(historial);
        em.getTransaction().commit();
        return actualizado;
    }

    public void eliminar(HistorialMedico historial) {
        em.getTransaction().begin();
        em.remove(em.contains(historial) ? historial : em.merge(historial));
        em.getTransaction().commit();
    }

    public HistorialMedico buscarPorId(Long id) {
        return em.find(HistorialMedico.class, id);
    }
}
