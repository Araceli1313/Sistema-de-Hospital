package com.aasencio.models;

import jakarta.persistence.*;

@Entity
@Table(name = "historial_medico")
public class HistorialMedico {
    @Id
    private Long id;

    private String alergias;
    private String antecedentes;
    private String observaciones;

    @OneToOne
    @MapsId
    @JoinColumn(name = "paciente_id", foreignKey = @ForeignKey(name = "fk_historial_paciente"))
    private Paciente paciente;

    // getters y setters
}
