package com.aasencio;

import com.aasencio.Service;
import com.aasencio.models;
import com.aasencio.util.JPAUtil;
import jakarta.persistence.EntityManager;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class App {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManager();

        PacienteService pacienteService = new PacienteService(em);
        MedicoService medicoService = new MedicoService(em);
        HistorialService historialService = new HistorialService(em);
        CitaService citaService = new CitaService(em);

        boolean salir = false;
        while (!salir) {
            System.out.println("\n=== Sistema Hospital ===");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Crear/editar historial médico");
            System.out.println("3. Registrar médico");
            System.out.println("4. Agendar cita");
            System.out.println("5. Cambiar estado de una cita");
            System.out.println("6. Consultas");
            System.out.println("7. Eliminar");
            System.out.println("8. Semilla de datos");
            System.out.println("9. Salir");
            System.out.print("Opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> registrarPaciente(pacienteService);
                case 2 -> editarHistorial(pacienteService, historialService);
                case 3 -> registrarMedico(medicoService);
                case 4 -> agendarCita(pacienteService, medicoService, citaService);
                case 5 -> cambiarEstadoCita(citaService);
                case 6 -> consultas(pacienteService, medicoService, citaService, historialService);
                case 7 -> eliminar(pacienteService, citaService);
                case 8 -> semilla(pacienteService, medicoService);
                case 9 -> salir = true;
                default -> System.out.println("Opción inválida");
            }
        }
        em.close();
    }

    private static void registrarPaciente(PacienteService service) {
        Paciente p = new Paciente();
        System.out.print("Nombre: "); p.setNombre(sc.nextLine());
        System.out.print("DPI: "); p.setDpi(sc.nextLine());
        System.out.print("Email: "); p.setEmail(sc.nextLine());
        System.out.print("Teléfono: "); p.setTelefono(sc.nextLine());
        System.out.print("Fecha nacimiento (yyyy-MM-dd): ");
        p.setFechaNacimiento(LocalDate.parse(sc.nextLine()));

        service.registrarPaciente(p);
        System.out.println("Paciente registrado.");
    }

    private static void editarHistorial(PacienteService pacienteService, HistorialService historialService) {
        listarPacientes(pacienteService);
        System.out.print("ID paciente: ");
        Long id = sc.nextLong(); sc.nextLine();
        Paciente paciente = pacienteService.buscarPorId(id);

        if (paciente == null) {
            System.out.println("Paciente no encontrado.");
            return;
        }

        HistorialMedico h = new HistorialMedico();
        h.setPaciente(paciente);

        System.out.print("Alergias: "); h.setAlergias(sc.nextLine());
        System.out.print("Antecedentes: "); h.setAntecedentes(sc.nextLine());
        System.out.print("Observaciones: "); h.setObservaciones(sc.nextLine());

        historialService.guardarHistorial(h);
        System.out.println("Historial guardado.");
    }

    private static void registrarMedico(MedicoService service) {
        Medico m = new Medico();
        System.out.print("Nombre: "); m.setNombre(sc.nextLine());
        System.out.print("Colegiado: "); m.setColegiado(sc.nextLine());
        System.out.print("Email: "); m.setEmail(sc.nextLine());
        System.out.print("Especialidad (PEDIATRIA, CARDIOLOGIA, NEUROLOGIA, GENERAL): ");
        m.setEspecialidad(Especialidad.valueOf(sc.nextLine().toUpperCase()));

        service.registrarMedico(m);
        System.out.println("Médico registrado.");
    }

    private static void agendarCita(PacienteService pacienteService, MedicoService medicoService, CitaService citaService) {
        listarPacientes(pacienteService);
        System.out.print("ID paciente: ");
        Long idPaciente = sc.nextLong(); sc.nextLine();
        Paciente paciente = pacienteService.buscarPorId(idPaciente);

        List<Medico> medicos = medicoService.listarMedicos();
        medicos.forEach(m -> System.out.println(m.getId() + " - " + m.getNombre()));
        System.out.print("ID médico: ");
        Long idMedico = sc.nextLong(); sc.nextLine();
        Medico medico = medicoService.buscarPorId(idMedico);

        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setMedico(medico);

        System.out.print("Fecha y hora (yyyy-MM-dd HH:mm): ");
        String fechaHoraStr = sc.nextLine();
        cita.setFechaHora(LocalDateTime.parse(fechaHoraStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));

        System.out.print("Motivo: "); cita.setMotivo(sc.nextLine());
        cita.setEstado(EstadoCita.PROGRAMADA);

        citaService.agendarCita(cita);
        System.out.println("Cita agendada.");
    }

    private static void cambiarEstadoCita(CitaService citaService) {
        listarCitas(citaService);
        System.out.print("ID cita: ");
        Long id = sc.nextLong(); sc.nextLine();
        Cita cita = citaService.buscarPorId(id);

        if (cita == null) {
            System.out.println("Cita no encontrada.");
            return;
        }

        System.out.print("Nuevo estado (PROGRAMADA, ATENDIDA, CANCELADA): ");
        cita.setEstado(EstadoCita.valueOf(sc.nextLine().toUpperCase()));
        citaService.agendarCita(cita);
        System.out.println("Estado actualizado.");
    }

    private static void consultas(PacienteService pacienteService, MedicoService medicoService,
                                  CitaService citaService, HistorialService historialService) {
        System.out.println("6.1 Listar pacientes con sus citas");
        System.out.println("6.2 Listar médicos con próximas citas");
        System.out.println("6.3 Buscar citas por rango de fechas");
        System.out.println("6.4 Ver historial médico de un paciente");
        System.out.print("Sub-opción: ");
        int sub = sc.nextInt(); sc.nextLine();

        switch (sub) {
            case 1 -> {
                List<Paciente> pacientes = pacienteService.listarPacientes();
                pacientes.forEach(p -> {
                    System.out.println(p.getId() + " - " + p.getNombre());
                    p.getCitas().forEach(c -> System.out.println("   * " + c.getFechaHora() + " - " + c.getMotivo()));
                });
            }
            case 2 -> {
                List<Medico> medicos = medicoService.listarMedicos();
                medicos.forEach(m -> {
                    System.out.println(m.getId() + " - " + m.getNombre());
                    citaService.proximasCitasPorMedico(m).forEach(c ->
                            System.out.println("   * " + c.getFechaHora() + " - " + c.getMotivo()));
                });
            }
            case 3 -> {
                System.out.print("Fecha inicio (yyyy-MM-dd HH:mm): ");
                LocalDateTime inicio = LocalDateTime.parse(sc.nextLine(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                System.out.print("Fecha fin (yyyy-MM-dd HH:mm): ");
                LocalDateTime fin = LocalDateTime.parse(sc.nextLine(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                citaService.buscarPorRangoFechas(inicio, fin)
                        .forEach(c -> System.out.println(c.getId() + " - " + c.getFechaHora() + " - " + c.getMotivo()));
            }
            case 4 -> {
                listarPacientes(pacienteService);
                System.out.print("ID paciente: ");
                Long idPaciente = sc.nextLong(); sc.nextLine();
                HistorialMedico h = historialService.buscarPorId(idPaciente);
                if (h == null) {
                    System.out.println("Este paciente no tiene historial médico.");
                } else {
                    System.out.println("Alergias: " + h.getAlergias());
                    System.out.println("Antecedentes: " + h.getAntecedentes());
                    System.out.println("Observaciones: " + h.getObservaciones());
                }
            }
        }
    }

    private static void eliminar(PacienteService pacienteService, CitaService citaService) {
        System.out.println("7.1 Eliminar cita");
        System.out.println("7.2 Eliminar paciente");
        System.out.print("Sub-opción: ");
        int sub = sc.nextInt(); sc.nextLine();

        switch (sub) {
            case 1 -> {
                listarCitas(citaService);
                System.out.print("ID cita: ");
                Long idCita = sc.nextLong(); sc.nextLine();
                Cita cita = citaService.buscarPorId(idCita);
                if (cita != null) {
                    citaService.eliminarCita(cita);
                    System.out.println("Cita eliminada.");
                }
            }
            case 2 -> {
                listarPacientes(pacienteService);
                System.out.print("ID paciente: ");
                Long idPaciente = sc.nextLong(); sc.nextLine();
                Paciente p = pacienteService.buscarPorId(idPaciente);
                if (p != null) {
                    pacienteService.eliminarPaciente(p);
                    System.out.println("Paciente eliminado.");
                }
            }
        }
    }

    private static void semilla(PacienteService pacienteService, MedicoService medicoService) {
        Paciente p1 = new Paciente();
        p1.setNombre("Juan Perez");
        p1.setDpi("123456789");
        p1.setEmail("juan@mail.com");
        p1.setTelefono("555-1111");
        p1.setFechaNacimiento(LocalDate.of(1990, 5, 20));
        pacienteService.registrarPaciente(p1);

        Medico m1 = new Medico();
        m1.setNombre("Dra. Ana Gomez");
        m1.setColegiado("MG123");
        m1.setEmail("ana@mail.com");
        m1.setEspecialidad(Especialidad.GENERAL);
        medicoService.registrarMedico(m1);

        System.out.println("Datos de prueba cargados.");
    }

    private static void listarPacientes(PacienteService pacienteService) {
        pacienteService.listarPacientes()
                .forEach(p -> System.out.println(p.getId() + " - " + p.getNombre()));
    }

    private static void listarCitas(CitaService citaService) {
        citaService.listarCitas()
                .forEach(c -> System.out.println(c.getId() + " - " + c.getFechaHora() + " - " + c.getMotivo()));
    }
}
