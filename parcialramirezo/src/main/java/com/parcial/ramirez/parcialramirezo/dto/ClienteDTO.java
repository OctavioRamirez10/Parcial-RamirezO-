package com.parcial.ramirez.parcialramirezo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ClienteDTO {
    @JsonProperty("nombre_completo")
    private String nombreCompleto;
    private String dni;
    @JsonProperty("fecha_nacimiento")
    private String fechaNacimiento;

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
}