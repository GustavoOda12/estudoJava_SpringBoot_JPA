package br.fiap.com.EstudoExame2.repository;

import br.fiap.com.EstudoExame2.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, String> {
}
