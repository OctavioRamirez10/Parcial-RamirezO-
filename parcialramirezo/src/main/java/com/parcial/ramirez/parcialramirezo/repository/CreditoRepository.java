package com.parcial.ramirez.parcialramirezo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.parcial.ramirez.parcialramirezo.model.Credito; 
import java.util.List;

public interface CreditoRepository extends JpaRepository<Credito, Long> {

    List<Credito> findByClienteId(Long clienteId);


    List<Credito> findByClienteIdAndEstado(Long clienteId, Credito.EstadoCredito estado);
}