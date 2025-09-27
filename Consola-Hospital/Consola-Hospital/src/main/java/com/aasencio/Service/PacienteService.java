package com.aasencio.Service;

import com.aasencio.models.Paciente;
import com.aasencio.repository.PacienteRepository;
import jakarta.persistence.EntityManager;
import java.util.List;

public class PacienteService {
    private PacienteRepository repo;

    public PacienteService(EntityManager em) {
        this.repo = new PacienteRepository(em);
    }

    public void registrarPaciente(Paciente p) {
        if (p.getDpi() == null || p.getDpi().isBlank()) {
            throw new IllegalArgumentException("El DPI no puede estar vacío");
        }
        if (p.getEmail() == null || !p.getEmail().contains("@")) {
            throw new IllegalArgumentException("El email no es válido");
        }
        repo.guardar(p);
    }

    public List<Paciente> listarPacientes() {
        return repo.listarTodos();
    }

    public Paciente buscarPorId(Long id) {
        return repo.buscarPorId(id);
    }

    public void eliminarPaciente(Paciente p) {
        repo.eliminar(p);
    }
}


