package com.aasencio.Service;

import com.aasencio.models.Cita;
import com.aasencio.models.Medico;
import com.aasencio.repository.CitaRepository;
import jakarta.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.List;

public class CitaService {
    private CitaRepository repo;

    public CitaService(EntityManager em) {
        this.repo = new CitaRepository(em);
    }

    public void agendarCita(Cita c) {
        if (c.getFechaHora().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("La cita no puede estar en el pasado");
        }
        repo.guardar(c);
    }

    public List<Cita> listarCitas() {
        return repo.listarTodos();
    }

    public Cita buscarPorId(Long id) {
        return repo.buscarPorId(id);
    }

    public void eliminarCita(Cita c) {
        repo.eliminar(c);
    }

    public List<Cita> buscarPorRangoFechas(LocalDateTime inicio, LocalDateTime fin) {
        return repo.buscarPorRangoFechas(inicio, fin);
    }

    public List<Cita> proximasCitasPorMedico(Medico medico) {
        return repo.proximasCitasPorMedico(medico);
    }
}
