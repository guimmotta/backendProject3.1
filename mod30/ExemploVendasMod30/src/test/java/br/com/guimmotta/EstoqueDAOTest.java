package br.com.guimmotta;

import static org.junit.Assert.*;
import java.math.BigDecimal;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import br.com.guimmotta.dao.EstoqueDAO;
import br.com.guimmotta.dao.IEstoqueDAO;
import br.com.guimmotta.dao.IProdutoDAO;
import br.com.guimmotta.dao.ProdutoDAO;
import br.com.guimmotta.domain.Estoque;
import br.com.guimmotta.domain.Produto;

public class EstoqueDAOTest {

    private IEstoqueDAO estoqueDAO;
    private IProdutoDAO produtoDAO;
    private Produto produto;
    private Estoque estoque;

    @Before
    public void setUp() throws Exception {
        estoqueDAO = new EstoqueDAO();
        produtoDAO = new ProdutoDAO();

        produto = new Produto();
        produto.setCodigo("P001");
        produto.setNome("Teclado Mecânico");
        produto.setDescricao("Teclado RGB Switch Blue");
        produto.setValor(new BigDecimal("350.00"));
        produto.setCategoria("Periféricos");
        produtoDAO.cadastrar(produto);

        produto = produtoDAO.consultar("P001");

        estoque = new Estoque();
        estoque.setProduto(produto);
        estoque.setQuantidade(50);
    }

    @After
    public void tearDown() throws Exception {
        if (estoque.getId() != null) estoqueDAO.excluir(estoque.getId());
        produtoDAO.excluir(produto.getCodigo());
    }

    @Test
    public void deveCadastrarEstoqueTest() throws Exception {
        Boolean result = estoqueDAO.cadastrar(estoque);
        assertTrue(result);
        assertNotNull(estoque.getId());
    }

    @Test
    public void deveBuscarEstoquePorProdutoTest() throws Exception {
        estoqueDAO.cadastrar(estoque);
        Estoque estoqueBD = estoqueDAO.buscarPorProdutoId(produto.getId());
        assertNotNull(estoqueBD);
        assertEquals(50, (int) estoqueBD.getQuantidade());
        assertEquals("P001", estoqueBD.getProduto().getCodigo());
        assertEquals("Periféricos", estoqueBD.getProduto().getCategoria());
    }

    @Test
    public void deveAtualizarEstoqueTest() throws Exception {
        estoqueDAO.cadastrar(estoque);
        estoque.setQuantidade(100);
        estoqueDAO.alterar(estoque);
        Estoque estoqueBD = estoqueDAO.buscarPorProdutoId(produto.getId());
        assertEquals(100, (int) estoqueBD.getQuantidade());
    }

    @Test
    public void deveExcluirEstoqueTest() throws Exception {
        estoqueDAO.cadastrar(estoque);
        estoqueDAO.excluir(estoque.getId());
        Estoque estoqueBD = estoqueDAO.buscarPorProdutoId(produto.getId());
        assertNull(estoqueBD);
        estoque.setId(null);
    }
}
