package com.meditrack.espe_meditrack.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Entidad inmutable que representa una cita médica.
 * La clase es final para impedir que pueda heredarse y modificarse como lo exige la actividad.
 */
public final class Appointment {

    private final String id;
    private final String patientName;
    private final String specialty;
    private final Double costUsd;
    private final List<String> notifyEmails;

    /**
     * En el Constructor.
     * Se realiza una copia defensiva de la lista recibida para impedir
     * que cambios externos afecten al objeto.
     */
    public Appointment(String id,
                       String patientName,
                       String specialty,
                       Double costUsd,
                       List<String> notifyEmails) {

        this.id = id;
        this.patientName = patientName;
        this.specialty = specialty;
        this.costUsd = costUsd;

        // Copia defensiva
        this.notifyEmails = new ArrayList<>(notifyEmails);
    }

    public String getId() {
        return id;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getSpecialty() {
        return specialty;
    }

    public Double getCostUsd() {
        return costUsd;
    }

    /**
     * Devuelve una copia de solo lectura de la lista.
     * Así nadie puede modificar el estado interno del objeto.
     */
    public List<String> getNotifyEmails() {
        return Collections.unmodifiableList(new ArrayList<>(notifyEmails));
    }
}