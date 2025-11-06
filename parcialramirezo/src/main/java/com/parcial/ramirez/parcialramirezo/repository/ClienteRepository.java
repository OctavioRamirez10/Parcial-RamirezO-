package com.parcial.ramirez.parcialramirezo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.parcial.ramirez.parcialramirezo.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}