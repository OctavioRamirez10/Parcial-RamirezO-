package com.parcial.ramirez.parcialramirezo.dto;

import com.parcial.ramirez.parcialramirezo.model.Credito;
import java.math.BigDecimal;
import java.time.LocalDate;

public class CreditoDTO {

    private BigDecimal montoSolicitado;
    private Integer cuotas;
    private Credito.EstadoCredito estado;
    private Long clienteId;
    private LocalDate fechaSolicitud;
    private BigDecimal montoTotal;

    public BigDecimal getMontoSolicitado() {
        return montoSolicitado;
    }

    public void setMontoSolicitado(BigDecimal montoSolicitado) {
        this.montoSolicitado = montoSolicitado;
    }

    public Integer getCuotas() {
        return cuotas;
    }

    public void setCuotas(Integer cuotas) {
        this.cuotas = cuotas;
    }

    public Credito.EstadoCredito getEstado() {
        return estado;
    }

    public void setEstado(Credito.EstadoCredito estado) {
        this.estado = estado;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(BigDecimal montoTotal) {
        this.montoTotal = montoTotal;
    }
}