package br.com.guimmotta;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.math.BigDecimal;
import br.com.guimmotta.dao.IProdutoDAO;
import br.com.guimmotta.dao.ProdutoDAO;
import br.com.guimmotta.domain.Produto;

public class ProdutoDAOTest {

    private IProdutoDAO produtoDAO;
    private Produto produto;

    @Before
    public void setUp() {
        produtoDAO = new ProdutoDAO();
        produto = new Produto();
        produto.setCodigo("P001");
        produto.setNome("Notebook");
        produto.setDescricao("Notebook i7 16GB RAM");
        produto.setValor(new BigDecimal("3500.00"));
        produto.setCategoria("Eletrônicos");
    }

    @After
    public void tearDown() throws Exception {
        produtoDAO.excluir(produto.getCodigo());
    }

    @Test
    public void deveCadastrarProdutoTest() throws Exception {
        Boolean result = produtoDAO.cadastrar(produto);
        assertTrue(result);
        Produto produtoBD = produtoDAO.consultar(produto.getCodigo());
        assertNotNull(produtoBD);
        assertEquals(produto.getNome(), produtoBD.getNome());
        assertEquals(produto.getCategoria(), produtoBD.getCategoria());
    }

    @Test
    public void deveAtualizarProdutoTest() throws Exception {
        produtoDAO.cadastrar(produto);
        produto.setNome("Notebook Atualizado");
        produto.setCategoria("Informática");
        produtoDAO.alterar(produto);
        Produto produtoBD = produtoDAO.consultar(produto.getCodigo());
        assertEquals("Notebook Atualizado", produtoBD.getNome());
        assertEquals("Informática", produtoBD.getCategoria());
    }
}
