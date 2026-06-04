package br.com.guimmotta.produtoservice.repository;

import br.com.guimmotta.produtoservice.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
