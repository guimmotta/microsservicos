package br.com.guimmotta.produtoservice.controller;

import br.com.guimmotta.produtoservice.entity.Produto;
import br.com.guimmotta.produtoservice.service.ProdutoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProdutoController.class)
class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ProdutoService produtoService;

    @Test
    void deveCriarProduto() throws Exception {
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

        when(produtoService.salvar(any(Produto.class))).thenReturn(produtoSalvo);

        mockMvc.perform(post("/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(produto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nome").value("Teclado Mecânico"));
    }
}
