package model.entities;

import java.io.Serializable;
import java.sql.Date;
import java.util.Objects;

import model.enumeration.FormaPagamento;

public class Lancamento implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private Integer id;
	private Date data;
	private TipoMovimento tipoMovimento;
	private String descricao;
	private Valor valor;
	private FormaPagamento formaPagamento;
	private Integer quantidadeParcelas;
	private Date vencimento;
	private Boolean debitado;
	
	public Lancamento() {}

	public Lancamento(Integer id, Date data, TipoMovimento tipoMovimento, String descricao, Valor valor, FormaPagamento formaPagamento,
			Integer quantidadeParcelas, Date vencimento, Boolean debitado) {
		this.id = id;
		this.data = data;
		this.tipoMovimento = tipoMovimento;
		this.descricao = descricao;
		this.valor = valor;
		this.formaPagamento = formaPagamento;
		this.quantidadeParcelas = quantidadeParcelas;
		this.vencimento = vencimento;
		this.debitado = debitado;
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}

	public Date getData() {
		return data;
	}
	public void setData(Date data) {
		this.data = data;
	}

	public TipoMovimento getTipo() {
		return tipoMovimento;
	}
	public void setTipo(TipoMovimento tipo) {
		this.tipoMovimento = tipo;
	}

	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public Valor getValor() {
		return valor;
	}
	public void setValor(Valor valor) {
		this.valor = valor;
	}

	public FormaPagamento getFormaPagamento() {
		return formaPagamento;
	}
	public void setFormaPagamento(FormaPagamento formaPagamento) {
		this.formaPagamento = formaPagamento;
	}

	public Integer getQuantidadeParcelas() {
		return quantidadeParcelas;
	}
	public void setQuantidadeParcelas(Integer quantidadeParcelas) {
		this.quantidadeParcelas = quantidadeParcelas;
	}

	public Date getVencimento() {
		return vencimento;
	}
	public void setVencimento(Date vencimento) {
		this.vencimento = vencimento;
	}

	public Boolean getDebitado() {
		return debitado;
	}
	public void setDebitado(Boolean debitado) {
		this.debitado = debitado;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Lancamento other = (Lancamento) obj;
		return Objects.equals(id, other.id);
	}

	@Override
	public String toString() {
		return "Lancamento [id=" + id + ", data=" + data + ", tipoMovimento=" + tipoMovimento + ", descricao=" + descricao + ", valor="
				+ valor + ", formaPagamento=" + formaPagamento + ", quantidadeParcelas=" + quantidadeParcelas
				+ ", vencimento=" + vencimento + ", debitado=" + debitado + "]";
	}
}