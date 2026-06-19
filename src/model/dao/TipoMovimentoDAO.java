package model.dao;

import java.util.List;

import model.entities.TipoMovimento;

public interface TipoMovimentoDAO {
    void insert(TipoMovimento tipo);
    void deleteById(Integer id);
    TipoMovimento findById(Integer id);
    List<TipoMovimento> findAll();
}
