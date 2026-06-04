package br.com.guimmotta;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import br.com.guimmotta.dao.ClienteDAO;
import br.com.guimmotta.dao.IClienteDAO;
import br.com.guimmotta.domain.Cliente;

public class ClienteDAOTest {

    private IClienteDAO clienteDAO;
    private Cliente cliente;

    @Before
    public void setUp() {
        clienteDAO = new ClienteDAO();
        cliente = new Cliente();
        cliente.setNome("Aguinaldo Motta");
        cliente.setCpf(12345678900L);
        cliente.setTel(35997560301L);
        cliente.setEnd("Rua das Flores");
        cliente.setNumero(100);
        cliente.setCidade("Pouso Alegre");
        cliente.setEstado("MG");
        cliente.setEmail("aguinaldo@email.com");
    }

    @After
    public void tearDown() throws Exception {
        clienteDAO.excluir(cliente.getCpf());
    }

    @Test
    public void deveCadastrarClienteTest() throws Exception {
        Boolean result = clienteDAO.cadastrar(cliente);
        assertTrue(result);
        Cliente clienteBD = clienteDAO.consultar(cliente.getCpf());
        assertNotNull(clienteBD);
        assertEquals(cliente.getNome(), clienteBD.getNome());
        assertEquals(cliente.getEmail(), clienteBD.getEmail());
    }

    @Test
    public void deveAtualizarClienteTest() throws Exception {
        clienteDAO.cadastrar(cliente);
        cliente.setNome("Nome Atualizado");
        cliente.setEmail("novo@email.com");
        clienteDAO.alterar(cliente);
        Cliente clienteBD = clienteDAO.consultar(cliente.getCpf());
        assertEquals("Nome Atualizado", clienteBD.getNome());
        assertEquals("novo@email.com", clienteBD.getEmail());
    }

    @Test
    public void deveBuscarTodosClientesTest() throws Exception {
        clienteDAO.cadastrar(cliente);
        assertFalse(clienteDAO.buscarTodos().isEmpty());
    }
}
