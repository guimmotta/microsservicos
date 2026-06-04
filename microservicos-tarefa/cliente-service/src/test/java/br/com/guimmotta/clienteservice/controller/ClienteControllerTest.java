package br.com.guimmotta.clienteservice.controller;

import br.com.guimmotta.clienteservice.entity.Cliente;
import br.com.guimmotta.clienteservice.service.ClienteService;
import com.fasterxml.jackson.databind.ObjectMapper;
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

@WebMvcTest(ClienteController.class)
class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ClienteService clienteService;

    @Test
    void deveCriarCliente() throws Exception {
        Cliente cliente = Cliente.builder()
                .nome("Aguinaldo Motta")
                .email("aguinaldo@email.com")
                .cpf("12345678900")
                .build();

        Cliente clienteSalvo = Cliente.builder()
                .id(1L)
                .nome("Aguinaldo Motta")
                .email("aguinaldo@email.com")
                .cpf("12345678900")
                .build();

        when(clienteService.salvar(any(Cliente.class))).thenReturn(clienteSalvo);

        mockMvc.perform(post("/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cliente)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nome").value("Aguinaldo Motta"));
    }
}
