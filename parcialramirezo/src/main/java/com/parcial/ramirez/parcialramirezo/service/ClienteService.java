package com.parcial.ramirez.parcialramirezo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.parcial.ramirez.parcialramirezo.repository.ClienteRepository;
import com.parcial.ramirez.parcialramirezo.model.Cliente;
import com.parcial.ramirez.parcialramirezo.dto.ClienteDTO;
import com.parcial.ramirez.parcialramirezo.exception.RecursoNoEncontradoException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public List<ClienteDTO> listarClientes() {
        return clienteRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ClienteDTO buscarClientePorId(Long id) {
        Cliente c = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado con ID: " + id));
        return toDTO(c);
    }

    public Cliente registrarCliente(Cliente cliente) {
        if (cliente.getFechaNacimiento() == null) {
            throw new IllegalArgumentException("fecha_nacimiento es obligatoria y debe tener formato yyyy-MM-dd");
        }
        return clienteRepository.save(cliente);
    }

    public Cliente actualizarCliente(Long id, Cliente cliente) {
        Cliente c = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado con ID: " + id));

        if (cliente.getNombre() != null) c.setNombre(cliente.getNombre());
        if (cliente.getApellido() != null) c.setApellido(cliente.getApellido());
        if (cliente.getDocumento() != null) c.setDocumento(cliente.getDocumento());
        if (cliente.getFechaNacimiento() != null) c.setFechaNacimiento(cliente.getFechaNacimiento());

        return clienteRepository.save(c);
    }

    public void eliminarCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Cliente no encontrado con ID: " + id);
        }
        clienteRepository.deleteById(id);
    }


    private ClienteDTO toDTO(Cliente c) {
        ClienteDTO dto = new ClienteDTO();
        dto.setNombreCompleto(c.getNombre() + " " + c.getApellido());
        dto.setDni(c.getDocumento());
        if (c.getFechaNacimiento() != null) dto.setFechaNacimiento(c.getFechaNacimiento().format(formatter));
        return dto;
    }
}