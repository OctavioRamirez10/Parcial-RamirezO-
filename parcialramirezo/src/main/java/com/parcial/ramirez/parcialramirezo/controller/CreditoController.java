package com.parcial.ramirez.parcialramirezo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.parcial.ramirez.parcialramirezo.service.CreditoService;
import com.parcial.ramirez.parcialramirezo.dto.CreditoDTO;
import com.parcial.ramirez.parcialramirezo.model.Credito;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/solicitudes")
public class CreditoController {

    @Autowired
    private CreditoService creditoService;

    @PostMapping
    public ResponseEntity<Credito> crearSolicitud(@RequestBody Credito credito) {
        Credito created = creditoService.crearCredito(credito);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }


    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<CreditoDTO>> obtenerSolicitudesPorCliente(@PathVariable Long clienteId) {
        List<CreditoDTO> solicitudes = creditoService.obtenerSolicitudesPorCliente(clienteId);
        return ResponseEntity.ok(solicitudes);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Credito> actualizarEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String estadoNuevo = body.get("estado");
        if (estadoNuevo == null || estadoNuevo.isEmpty()) {
            throw new IllegalArgumentException("El campo 'estado' es requerido en el body");
        }
        
        Credito updated = creditoService.actualizarEstado(id, estadoNuevo);
        return ResponseEntity.ok(updated);
    }
}