package br.com.guimmotta.produtoservice.service;

import br.com.guimmotta.produtoservice.entity.Produto;
import br.com.guimmotta.produtoservice.exception.RecursoNaoEncontradoException;
import br.com.guimmotta.produtoservice.repository.ProdutoRepository;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @InjectMocks
    private ProdutoService produtoService;

    @Test
    void deveSalvarProduto() {
        Produto produto = Produto.builder()
                .nome("Teclado Mecânico")
                .descricao("Teclado gamer ABNT2")
                .preco(new BigDecimal("199.90"))
                .estoque(15)
                .build();

        Produto produtoSalvo = Produto.builder()
                .id(1L)
                .nome("Teclado Mecânico")
                .descricao("Teclado gamer ABNT2")
                .preco(new BigDecimal("199.90"))
                .estoque(15)
                .build();

        when(produtoRepository.save(any(Produto.class))).thenReturn(produtoSalvo);

        Produto resultado = produtoService.salvar(produto);

        assertEquals(1L, resultado.getId());
        assertEquals("Teclado Mecânico", resultado.getNome());
        verify(produtoRepository).save(produto);
    }

    @Test
    void deveBuscarProdutoPorId() {
        Produto produto = Produto.builder()
                .id(1L)
                .nome("Teclado Mecânico")
                .descricao("Teclado gamer ABNT2")
                .preco(new BigDecimal("199.90"))
                .estoque(15)
                .build();

        when(produtoRepository.findById(1L)).thenReturn(Optional.of(produto));

        Produto resultado = produtoService.buscarPorId(1L);

        assertEquals(1L, resultado.getId());
        assertEquals("Teclado Mecânico", resultado.getNome());
    }

    @Test
    void deveLancarErroQuandoProdutoNaoExistir() {
        when(produtoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class, () -> produtoService.buscarPorId(99L));
    }
}
