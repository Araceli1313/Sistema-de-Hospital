package com.aasencio.Service;

import com.aasencio.models.HistorialMedico;
import com.aasencio.repository.HistorialRepository;
import jakarta.persistence.EntityManager;

public class HistorialService {
    private HistorialRepository repo;

    public HistorialService(EntityManager em) {
        this.repo = new HistorialRepository(em);
    }

    public void guardarHistorial(HistorialMedico h) {
        repo.guardar(h);
    }

    public HistorialMedico buscarPorId(Long id) {
        return repo.buscarPorId(id);
    }

    public void eliminarHistorial(HistorialMedico h) {
        repo.eliminar(h);
    }
}
