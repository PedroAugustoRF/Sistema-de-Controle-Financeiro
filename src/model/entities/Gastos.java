package model.entities;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import model.dao.DAOFactory;
import model.dao.LancamentoDAO;

public class Gastos {
	LancamentoDAO lancamentoDAO = DAOFactory.createLancamentoDAO();
	private List<Lancamento> listaLancamentos = new ArrayList<>();

	public List<String> listarGastos() {
		listaLancamentos = lancamentoDAO.findAll();
		List<String> gastos = listaLancamentos.stream()
				.map(l -> l.getDescricao() + " - R$ " + l.getValor().getValor())
				.toList();
		
		return gastos;
	}
	
	public List<String> calcularGastosPeriodo(Date dataInicio, Date dataFim) {
		listaLancamentos = lancamentoDAO.findByPeriod(dataInicio, dataFim);
		List<String> gastos = listaLancamentos.stream()
				.map(l -> new java.text.SimpleDateFormat("dd/MM/yyyy").format(l.getData())
	                    + " - " + l.getDescricao() + " - R$ " + l.getValor().getValor())
				.toList();
		
		return gastos;
	}
	
	public Double somarGastos(List<String> gastos) {
		Double gastoTotal = gastos.stream()
				.map(g -> g.split("R\\$ ")[1])
				.mapToDouble(Double::parseDouble)
				.sum();
		
		return gastoTotal;
	}
}
