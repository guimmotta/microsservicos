package br.com.guimmotta.clienteservice.service;

import br.com.guimmotta.clienteservice.entity.Cliente;
import br.com.guimmotta.clienteservice.exception.RecursoNaoEncontradoException;
import br.com.guimmotta.clienteservice.repository.ClienteRepository;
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
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    void deveSalvarCliente() {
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

        when(clienteRepository.save(any(Cliente.class))).thenReturn(clienteSalvo);

        Cliente resultado = clienteService.salvar(cliente);

        assertEquals(1L, resultado.getId());
        assertEquals("Aguinaldo Motta", resultado.getNome());
        verify(clienteRepository).save(cliente);
    }

    @Test
    void deveBuscarClientePorId() {
        Cliente cliente = Cliente.builder()
                .id(1L)
                .nome("Aguinaldo Motta")
                .email("aguinaldo@email.com")
                .cpf("12345678900")
                .build();

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        Cliente resultado = clienteService.buscarPorId(1L);

        assertEquals(1L, resultado.getId());
        assertEquals("Aguinaldo Motta", resultado.getNome());
    }

    @Test
    void deveLancarErroQuandoClienteNaoExistir() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class, () -> clienteService.buscarPorId(99L));
    }
}
