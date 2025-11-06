package com.parcial.ramirez.parcialramirezo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.parcial.ramirez.parcialramirezo.repository.CreditoRepository;
import com.parcial.ramirez.parcialramirezo.repository.ClienteRepository;
import com.parcial.ramirez.parcialramirezo.model.Credito;
import com.parcial.ramirez.parcialramirezo.model.Cliente;
import com.parcial.ramirez.parcialramirezo.dto.CreditoDTO;
import com.parcial.ramirez.parcialramirezo.exception.RecursoNoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class CreditoService {

    private static final BigDecimal TASA_MENSUAL = new BigDecimal("0.10");

    @Autowired
    private CreditoRepository creditoRepository;
    
    @Autowired
    private ClienteRepository clienteRepository;


    public Credito crearCredito(Credito credito) {

        Cliente cliente = clienteRepository.findById(credito.getCliente().getId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado con ID: " + credito.getCliente().getId()));

        List<Credito> solicitudesPendientes = creditoRepository
                .findByClienteIdAndEstado(cliente.getId(), Credito.EstadoCredito.PENDIENTE);

        if (!solicitudesPendientes.isEmpty()) {
            throw new RecursoNoEncontradoException("El cliente ya tiene un crédito pendiente");
        }

        credito.setCliente(cliente);
        credito.setEstado(Credito.EstadoCredito.PENDIENTE);
        credito.setFechaSolicitud(LocalDate.now());

        BigDecimal montoTotal = calcularMontoTotal(credito.getMontoSolicitado(), credito.getCuotas());
        credito.setMontoTotal(montoTotal);
        
        return creditoRepository.save(credito);
    }


    public List<CreditoDTO> obtenerSolicitudesPorCliente(Long clienteId) {
        if (!clienteRepository.existsById(clienteId)) {
            throw new RecursoNoEncontradoException("Cliente no encontrado con ID: " + clienteId);
        }

        List<Credito> solicitudes = creditoRepository.findByClienteId(clienteId);
        return solicitudes.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }


    public Credito actualizarEstado(Long id, String nuevoEstadoStr) {
        Credito credito = creditoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Crédito no encontrado con ID: " + id));

        Credito.EstadoCredito estadoNuevo;
        try {
            estadoNuevo = Credito.EstadoCredito.valueOf(nuevoEstadoStr.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Estado inválido: " + nuevoEstadoStr);
        }

        if (estadoNuevo == Credito.EstadoCredito.PENDIENTE &&
            credito.getEstado() != Credito.EstadoCredito.PENDIENTE) {
            throw new RecursoNoEncontradoException("No se puede cambiar al estado PENDIENTE");
        }

        if (credito.getEstado() == estadoNuevo) {
            throw new RecursoNoEncontradoException("La solicitud ya se encuentra en el estado " + nuevoEstadoStr);
        }

        if (estadoNuevo != Credito.EstadoCredito.PAGADO &&
            estadoNuevo != Credito.EstadoCredito.CANCELADO) {
            throw new RecursoNoEncontradoException("Estado no válido. Solo se permite PAGADO o CANCELADO");
        }

        credito.setEstado(estadoNuevo);
        if (estadoNuevo == Credito.EstadoCredito.PAGADO) {
            credito.setFechaPago(LocalDate.now());
        } else if (estadoNuevo == Credito.EstadoCredito.CANCELADO) {
            credito.setFechaPago(null);
        }

        return creditoRepository.save(credito);
    }

    private BigDecimal calcularMontoTotal(BigDecimal montoSolicitado, Integer cuotas) {
        BigDecimal interesPorCuota = montoSolicitado.multiply(TASA_MENSUAL);
        BigDecimal interesTotal = interesPorCuota.multiply(new BigDecimal(cuotas));
        return montoSolicitado.add(interesTotal).setScale(2, RoundingMode.HALF_UP);
    }

    private CreditoDTO convertirADTO(Credito credito) {
        CreditoDTO dto = new CreditoDTO();
        dto.setMontoSolicitado(credito.getMontoSolicitado());
        dto.setCuotas(credito.getCuotas());
        dto.setEstado(credito.getEstado());
        dto.setClienteId(credito.getCliente().getId());
        dto.setFechaSolicitud(credito.getFechaSolicitud());
        dto.setMontoTotal(credito.getMontoTotal());
        return dto;
    }
}