package model.entities;

import java.io.Serializable;
import java.util.Objects;

public class TipoMovimento implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private Integer id;
	private String descricao;
	
	public TipoMovimento() {}

	public TipoMovimento(Integer id, String descricao) {
		this.id = id;
		this.descricao = descricao;
	}

	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}

	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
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
		TipoMovimento other = (TipoMovimento) obj;
		return Objects.equals(id, other.id);
	}

	@Override
	public String toString() {
		return "TipoMovimento [id=" + id + ", descricao=" + descricao + "]";
	}
}