package br.com.guimmotta.dao;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import br.com.guimmotta.dao.generic.GenericDAO;
import br.com.guimmotta.domain.Cliente;

public class ClienteDAO extends GenericDAO<Cliente, Long> implements IClienteDAO {

    public ClienteDAO() { super(); }

    @Override
    public Class<Cliente> getTipoClasse() { return Cliente.class; }

    @Override
    public void atualiarDados(Cliente entity, Cliente entityCadastrado) {
        entityCadastrado.setCidade(entity.getCidade());
        entityCadastrado.setCpf(entity.getCpf());
        entityCadastrado.setEnd(entity.getEnd());
        entityCadastrado.setEstado(entity.getEstado());
        entityCadastrado.setNome(entity.getNome());
        entityCadastrado.setNumero(entity.getNumero());
        entityCadastrado.setTel(entity.getTel());
        entityCadastrado.setEmail(entity.getEmail());
    }

    @Override
    protected String getQueryInsercao() {
        return "INSERT INTO TB_CLIENTE (ID, NOME, CPF, TEL, ENDERECO, NUMERO, CIDADE, ESTADO, EMAIL) " +
               "VALUES (nextval('sq_cliente'),?,?,?,?,?,?,?,?)";
    }

    @Override
    protected void setParametrosQueryInsercao(PreparedStatement stm, Cliente entity) throws SQLException {
        stm.setString(1, entity.getNome());
        stm.setLong(2, entity.getCpf());
        stm.setLong(3, entity.getTel());
        stm.setString(4, entity.getEnd());
        stm.setLong(5, entity.getNumero());
        stm.setString(6, entity.getCidade());
        stm.setString(7, entity.getEstado());
        stm.setString(8, entity.getEmail());
    }

    @Override
    protected String getQueryExclusao() { return "DELETE FROM TB_CLIENTE WHERE CPF = ?"; }

    @Override
    protected void setParametrosQueryExclusao(PreparedStatement stm, Long valor) throws SQLException {
        stm.setLong(1, valor);
    }

    @Override
    protected String getQueryAtualizacao() {
        return "UPDATE TB_CLIENTE SET NOME = ?, TEL = ?, ENDERECO = ?, NUMERO = ?, " +
               "CIDADE = ?, ESTADO = ?, EMAIL = ? WHERE CPF = ?";
    }

    @Override
    protected void setParametrosQueryAtualizacao(PreparedStatement stm, Cliente entity) throws SQLException {
        stm.setString(1, entity.getNome());
        stm.setLong(2, entity.getTel());
        stm.setString(3, entity.getEnd());
        stm.setLong(4, entity.getNumero());
        stm.setString(5, entity.getCidade());
        stm.setString(6, entity.getEstado());
        stm.setString(7, entity.getEmail());
        stm.setLong(8, entity.getCpf());
    }

    @Override
    protected void setParametrosQuerySelect(PreparedStatement stm, Long valor) throws SQLException {
        stm.setLong(1, valor);
    }
}
