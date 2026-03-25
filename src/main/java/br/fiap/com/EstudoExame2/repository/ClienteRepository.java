package br.fiap.com.EstudoExame2.repository;

import br.fiap.com.EstudoExame2.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, String> {
}
