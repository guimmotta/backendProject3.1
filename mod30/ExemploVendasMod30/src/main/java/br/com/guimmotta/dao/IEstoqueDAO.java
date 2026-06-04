package br.com.guimmotta.dao;

import br.com.guimmotta.dao.generic.IGenericDAO;
import br.com.guimmotta.domain.Estoque;
import br.com.guimmotta.exceptions.DAOException;

public interface IEstoqueDAO extends IGenericDAO<Estoque, Long> {
    Estoque buscarPorProdutoId(Long produtoId) throws DAOException;
}
