package com.meditrack.espe_meditrack.service;

import com.meditrack.espe_meditrack.model.Appointment;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class AppointmentService {

    /**
     * Devuelve únicamente las citas válidas de forma reactiva.
     */
    public Flux<Appointment> getValidAppointments() {

        return Flux.just(

                        new Appointment(
                                "A1",
                                "Juan Pérez",
                                "Cardiología",
                                50.0,
                                List.of("juan@gmail.com")
                        ),

                        new Appointment(
                                "A2",
                                "María López",
                                "Pediatría",
                                80.0,
                                List.of("maria@gmail.com")
                        ),

                        new Appointment(
                                "A3",
                                "Carlos Ruiz",
                                "Dermatología",
                                0.0,
                                List.of("carlos@gmail.com")
                        ),

                        new Appointment(
                                "A4",
                                "Ana Torres",
                                "Neurología",
                                120.0,
                                List.of()
                        ),

                        new Appointment(
                                "A5",
                                "Pedro Gómez",
                                "Traumatología",
                                100.0,
                                List.of("pedro@gmail.com")
                        )

                )

                // filter elimina las citas inválidas según la regla del negocio.
                .filter(appointment ->
                        appointment.getCostUsd() > 0 &&
                                !appointment.getNotifyEmails().isEmpty())

                // map transforma cada cita.
                // En este caso convierte la especialidad a MAYÚSCULAS.
                .map(appointment -> new Appointment(

                        appointment.getId(),
                        appointment.getPatientName(),
                        appointment.getSpecialty().toUpperCase(),
                        appointment.getCostUsd(),
                        appointment.getNotifyEmails()

                ))

                // Si después del filtro no queda ninguna cita,
                // emite una cita genérica.
                .defaultIfEmpty(

                        new Appointment(
                                "DEFAULT",
                                "Sin pacientes",
                                "GENERAL",
                                1.0,
                                List.of("default@meditrack.com")
                        )

                );

    }

    /**
     * Busca una cita por su identificador.
     */
    public Mono<Appointment> findById(String id) {

        return getValidAppointments()

                .filter(appointment ->
                        appointment.getId().equalsIgnoreCase(id))

                .next()

                // Si la cita no existe,
                // devuelve un error reactivo.
                .switchIfEmpty(
                        Mono.error(
                                new RuntimeException(
                                        "Cita no encontrada"
                                )
                        )
                );

    }
    /**
     * Método utilizado únicamente para las pruebas.
     * Permite verificar el funcionamiento de defaultIfEmpty.
     */
    public Flux<Appointment> getInvalidAppointments() {

        return Flux.just(

                        new Appointment(
                                "X1",
                                "Paciente 1",
                                "General",
                                0.0,
                                List.of("correo@gmail.com")
                        ),

                        new Appointment(
                                "X2",
                                "Paciente 2",
                                "General",
                                100.0,
                                List.of()
                        )

                )

                // Se eliminan todas las citas por ser inválidas.
                .filter(cita ->
                        cita.getCostUsd() > 0 &&
                                !cita.getNotifyEmails().isEmpty())

                // Como el flujo queda vacío,
                // defaultIfEmpty emitirá una cita genérica.
                .defaultIfEmpty(

                        new Appointment(
                                "DEFAULT",
                                "Sin pacientes",
                                "GENERAL",
                                1.0,
                                List.of("default@meditrack.com")
                        )

                );

    }

}