package com.aasencio.Service;

import com.aasencio.models.Medico;
import com.aasencio.repository.MedicoRepository;
import jakarta.persistence.EntityManager;
import java.util.List;

public class MedicoService {
    private MedicoRepository repo;

    public MedicoService(EntityManager em) {
        this.repo = new MedicoRepository(em);
    }

    public void registrarMedico(Medico m) {
        if (m.getColegiado() == null || m.getColegiado().isBlank()) {
            throw new IllegalArgumentException("El colegiado no puede estar vacío");
        }
        if (m.getEmail() == null || !m.getEmail().contains("@")) {
            throw new IllegalArgumentException("El email no es válido");
        }
        repo.guardar(m);
    }

    public List<Medico> listarMedicos() {
        return repo.listarTodos();
    }

    public Medico buscarPorId(Long id) {
        return repo.buscarPorId(id);
    }

    public void eliminarMedico(Medico m) {
        repo.eliminar(m);
    }
}
