package com.meditrack.espe_meditrack.model;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentTest {

    @Test
    void constructor_debeGuardarCorrectamenteLosDatos() {

        // Arrange
        List<String> emails = List.of("paciente@gmail.com");

        // Act
        Appointment appointment = new Appointment(
                "A1",
                "Juan Pérez",
                "Cardiología",
                50.0,
                emails
        );

        // Assert
        assertEquals("A1", appointment.getId());
        assertEquals("Juan Pérez", appointment.getPatientName());
        assertEquals("Cardiología", appointment.getSpecialty());
        assertEquals(50.0, appointment.getCostUsd());
        assertEquals(1, appointment.getNotifyEmails().size());
    }

    @Test
    void constructor_debeRealizarCopiaDefensiva() {

        // Arrange
        List<String> emails = new ArrayList<>();
        emails.add("correo@gmail.com");

        // Act
        Appointment appointment = new Appointment(
                "A2",
                "María López",
                "Pediatría",
                80.0,
                emails
        );

        // Se modifica la lista original
        emails.add("otro@gmail.com");

        // Assert
        assertEquals(1, appointment.getNotifyEmails().size());

        // Verifica que no sea la misma referencia
        assertNotSame(emails, appointment.getNotifyEmails());
    }
}