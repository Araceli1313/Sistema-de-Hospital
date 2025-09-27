package com.aasencio.Repository;

import com.aasencio.models.Paciente;
import jakarta.persistence.EntityManager;
import java.util.List;

public class PacienteRepository {
    private EntityManager em;

    public PacienteRepository(EntityManager em) {
        this.em = em;
    }

    public void guardar(Paciente paciente) {
        em.getTransaction().begin();
        em.persist(paciente);
        em.getTransaction().commit();
    }

    public Paciente actualizar(Paciente paciente) {
        em.getTransaction().begin();
        Paciente actualizado = em.merge(paciente);
        em.getTransaction().commit();
        return actualizado;
    }


    public void eliminar(Paciente paciente) {
        em.getTransaction().begin();
        em.remove(em.contains(paciente) ? paciente : em.merge(paciente));
        em.getTransaction().commit();
    }

    public Paciente buscarPorId(Long id) {
        return em.find(Paciente.class, id);
    }


    public List<Paciente> listarTodos() {
        return em.createQuery("SELECT p FROM Paciente p", Paciente.class)
                .getResultList();
    }
}
