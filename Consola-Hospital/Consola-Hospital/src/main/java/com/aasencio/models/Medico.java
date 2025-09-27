package com.aasencio.models;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medico", uniqueConstraints = {
        @UniqueConstraint(name = "uk_medico_colegiado", columnNames = "colegiado")
})
public class Medico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(nullable = false, unique = true)
    private String colegiado;

    @Enumerated(EnumType.STRING)
    private Especialidad especialidad;

    private String email;

    @OneToMany(mappedBy = "medico")
    private List<Cita> citas = new ArrayList<>();

    // getters y setters
}
