package com.meditrack.espe_meditrack.service;

import com.meditrack.espe_meditrack.model.Appointment;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

class AppointmentServiceTest {

    @Test
    void getValidAppointments_debeEmitirSoloLasTresValidas() {

        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Flux<Appointment> flujo = service.getValidAppointments();

        // Assert
        StepVerifier.create(flujo)
                .expectNextCount(3)
                .verifyComplete();
    }

    @Test
    void findById_idExistente_debeRetornarLaCita() {

        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Mono<Appointment> resultado = service.findById("A1");

        // Assert
        StepVerifier.create(resultado)
                .expectNextMatches(cita ->
                        cita.getId().equals("A1"))
                .verifyComplete();
    }

    @Test
    void findById_idInexistente_debeRetornarError() {

        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Mono<Appointment> resultado = service.findById("A100");

        // Assert
        StepVerifier.create(resultado)
                .expectError(RuntimeException.class)
                .verify();
    }
    // añadiendo la cuarta prueba Si todas las citas son inválidas, se emite una sola: la del defaultIfEmpty. segun rubrica de evaluación
    @Test
    void getInvalidAppointments_debeEmitirLaCitaPorDefecto() {

        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Flux<Appointment> flujo = service.getInvalidAppointments();

        // Assert
        StepVerifier.create(flujo)
                .expectNextMatches(cita ->
                        cita.getId().equals("DEFAULT"))
                .verifyComplete();
    }

}