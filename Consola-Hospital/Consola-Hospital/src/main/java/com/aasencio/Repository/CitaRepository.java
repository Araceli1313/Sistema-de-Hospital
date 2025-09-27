package com.aasencio.Repository;

import com.aasencio.models.Cita;
import com.aasencio.models.Medico;
import jakarta.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.List;

public class CitaRepository {
    private EntityManager em;

    public CitaRepository(EntityManager em) {
        this.em = em;
    }

    public void guardar(Cita cita) {
        em.getTransaction().begin();
        em.persist(cita);
        em.getTransaction().commit();
    }


    public Cita actualizar(Cita cita) {
        em.getTransaction().begin();
        Cita actualizado = em.merge(cita);
        em.getTransaction().commit();
        return actualizado;
    }

    public void eliminar(Cita cita) {
        em.getTransaction().begin();
        em.remove(em.contains(cita) ? cita : em.merge(cita));
        em.getTransaction().commit();
    }

    // READ (by ID)
    public Cita buscarPorId(Long id) {
        return em.find(Cita.class, id);
    }


    public List<Cita> listarTodos() {
        return em.createQuery("SELECT c FROM Cita c", Cita.class)
                .getResultList();
    }


    public List<Cita> buscarPorRangoFechas(LocalDateTime inicio, LocalDateTime fin) {
        return em.createQuery("SELECT c FROM Cita c WHERE c.fechaHora BETWEEN :inicio AND :fin", Cita.class)
                .setParameter("inicio", inicio)
                .setParameter("fin", fin)
                .getResultList();
    }

    public List<Cita> proximasCitasPorMedico(Medico medico) {
        return em.createQuery("SELECT c FROM Cita c WHERE c.medico = :medico ORDER BY c.fechaHora ASC", Cita.class)
                .setParameter("medico", medico)
                .getResultList();
    }
}

