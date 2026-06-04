package br.com.guimmotta.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import br.com.guimmotta.dao.generic.GenericDAO;
import br.com.guimmotta.domain.Estoque;
import br.com.guimmotta.domain.Produto;
import br.com.guimmotta.exceptions.DAOException;

public class EstoqueDAO extends GenericDAO<Estoque, Long> implements IEstoqueDAO {

    public EstoqueDAO() { super(); }

    @Override
    public Class<Estoque> getTipoClasse() { return Estoque.class; }

    @Override
    public void atualiarDados(Estoque entity, Estoque entityCadastrado) {
        entityCadastrado.setQuantidade(entity.getQuantidade());
        entityCadastrado.setProdutoId(entity.getProdutoId());
    }

    @Override
    protected String getQueryInsercao() {
        return "INSERT INTO TB_ESTOQUE (ID, PRODUTO_ID, QUANTIDADE) VALUES (nextval('sq_estoque'),?,?)";
    }

    @Override
    protected void setParametrosQueryInsercao(PreparedStatement stm, Estoque entity) throws SQLException {
        stm.setLong(1, entity.getProdutoId());
        stm.setInt(2, entity.getQuantidade());
    }

    @Override
    protected String getQueryExclusao() { return "DELETE FROM TB_ESTOQUE WHERE ID = ?"; }

    @Override
    protected void setParametrosQueryExclusao(PreparedStatement stm, Long valor) throws SQLException {
        stm.setLong(1, valor);
    }

    @Override
    protected String getQueryAtualizacao() {
        return "UPDATE TB_ESTOQUE SET QUANTIDADE = ? WHERE ID = ?";
    }

    @Override
    protected void setParametrosQueryAtualizacao(PreparedStatement stm, Estoque entity) throws SQLException {
        stm.setInt(1, entity.getQuantidade());
        stm.setLong(2, entity.getId());
    }

    @Override
    protected void setParametrosQuerySelect(PreparedStatement stm, Long valor) throws SQLException {
        stm.setLong(1, valor);
    }

    @Override
    public Estoque buscarPorProdutoId(Long produtoId) throws DAOException {
        Connection connection = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        try {
            connection = getConnection();
            String sql = "SELECT e.id, e.produto_id, e.quantidade, " +
                         "p.codigo, p.nome, p.descricao, p.valor, p.categoria " +
                         "FROM TB_ESTOQUE e JOIN TB_PRODUTO p ON e.produto_id = p.id " +
                         "WHERE e.produto_id = ?";
            stm = connection.prepareStatement(sql);
            stm.setLong(1, produtoId);
            rs = stm.executeQuery();
            if (rs.next()) {
                Estoque estoque = new Estoque();
                estoque.setId(rs.getLong("id"));
                estoque.setProdutoId(rs.getLong("produto_id"));
                estoque.setQuantidade(rs.getInt("quantidade"));
                Produto produto = new Produto();
                produto.setId(rs.getLong("produto_id"));
                produto.setCodigo(rs.getString("codigo"));
                produto.setNome(rs.getString("nome"));
                produto.setDescricao(rs.getString("descricao"));
                produto.setValor(rs.getBigDecimal("valor"));
                produto.setCategoria(rs.getString("categoria"));
                estoque.setProduto(produto);
                return estoque;
            }
        } catch (SQLException e) {
            throw new DAOException("ERRO BUSCANDO ESTOQUE POR PRODUTO ", e);
        } finally {
            closeConnection(connection, stm, rs);
        }
        return null;
    }
}
