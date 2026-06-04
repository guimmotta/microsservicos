package br.com.guimmotta.clienteservice.repository;

import br.com.guimmotta.clienteservice.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
