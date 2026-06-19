package model.dao;

import java.util.Date;
import java.util.List;

import model.entities.Lancamento;

public interface LancamentoDAO {
	void insert(Lancamento lancamento);
	void update(Lancamento lancamento);
	void deleteById(Integer id);
	Lancamento findById(Integer id);
	List<Lancamento> findByPeriod(Date dataInicio, Date dataFim);
	List<Lancamento> findAll();
}
