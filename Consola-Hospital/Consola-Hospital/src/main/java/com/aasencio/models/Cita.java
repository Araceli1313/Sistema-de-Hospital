package com.aasencio.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "cita", indexes = {
        @Index(name = "idx_cita_medico", columnList = "medico_id"),
        @Index(name = "idx_cita_paciente", columnList = "paciente_id"),
        @Index(name = "idx_cita_fecha", columnList = "fechaHora")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uk_cita_medico_fecha", columnNames = {"medico_id", "fechaHora"})
})
public class Cita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaHora;

    @Enumerated(EnumType.STRING)
    private EstadoCita estado;

    private String motivo;

    @ManyToOne
    @JoinColumn(name = "paciente_id", foreignKey = @ForeignKey(name = "fk_cita_paciente"))
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "medico_id", foreignKey = @ForeignKey(name = "fk_cita_medico"))
    private Medico medico;

    // getters y setters
}

