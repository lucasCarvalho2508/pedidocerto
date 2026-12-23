package com.lucasCarvalho2508.pedidocerto.repository;

import com.lucasCarvalho2508.pedidocerto.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClienteRepository extends JpaRepository<Cliente, UUID> {
}
