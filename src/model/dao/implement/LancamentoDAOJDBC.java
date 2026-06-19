package model.dao.implement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import db.DB;
import db.DbException;
import db.DbIntegrityException;
import model.dao.LancamentoDAO;
import model.entities.Lancamento;
import model.entities.TipoMovimento;
import model.entities.Valor;
import model.enumeration.FormaPagamento;

public class LancamentoDAOJDBC implements LancamentoDAO {

	private Connection conn;

	public LancamentoDAOJDBC(Connection conn) {
		this.conn = conn;
	}

	@Override
	public void insert(Lancamento lancamento) {
		PreparedStatement ps = null;
		
		try {
			ps = conn.prepareStatement("INSERT INTO lancamento "
					                 + "(data, tipoid, descricao, valor, formaPagamento, quantidadeParcelas, vencimento, debitado) "
					                 + "VALUES "
					                 + "(?, ?, ?, ?, ?, ?, ?, ?)",
									 Statement.RETURN_GENERATED_KEYS);
			ps.setDate(1, lancamento.getData());
			ps.setInt(2, lancamento.getTipo().getId());
			ps.setString(3, lancamento.getDescricao());
			ps.setDouble(4, lancamento.getValor().getValor());
			ps.setString(5, lancamento.getFormaPagamento().name());
			ps.setInt(6, lancamento.getQuantidadeParcelas());
			ps.setDate(7, lancamento.getVencimento());
			ps.setBoolean(8, lancamento.getDebitado());
			
			int linhasAfetadas = ps.executeUpdate();
			
			if (linhasAfetadas > 0) {
				ResultSet rs = ps.getGeneratedKeys();
				if (rs.next()) {
					int id = rs.getInt(1);
					lancamento.setId(id);
				}
				DB.closeResultSet(rs);
			} else {
				throw new DbException("Erro inesperado! Nenhuma linha afetada.");
			}
			
		} catch (SQLException sqle) {
			throw new DbException(sqle.getMessage());
		} finally {
			DB.closeStatement(ps);
		}
	}

	@Override
	public void update(Lancamento lancamento) {
		PreparedStatement ps = null;
		
		try {
			ps = conn.prepareStatement("UPDATE lancamento "
					                 + "SET data = ?, tipoid = ?, descricao = ?, valor = ?, formaPagamento = ?, quantidadeParcelas = ?, vencimento = ?, debitado = ? "
					                 + "WHERE id = ?");
			ps.setDate(1, lancamento.getData());
			ps.setInt(2, lancamento.getTipo().getId());
			ps.setString(3, lancamento.getDescricao());
			ps.setDouble(4, lancamento.getValor().getValor());
			ps.setString(5, lancamento.getFormaPagamento().name());
			ps.setInt(6, lancamento.getQuantidadeParcelas());
			ps.setDate(7, lancamento.getVencimento());
			ps.setBoolean(8, lancamento.getDebitado());
			ps.setInt(9, lancamento.getId());
			ps.executeUpdate();
		} catch (SQLException sqle) {
			throw new DbException(sqle.getMessage());
		} finally {
			DB.closeStatement(ps);
		}
	}

	@Override
	public void deleteById(Integer id) {
		PreparedStatement ps = null;
		
		try {
			ps = conn.prepareStatement("DELETE FROM lancamento "
									 + "WHERE "
									 + "id = ?");
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (SQLException sqle) {
			throw new DbIntegrityException(sqle.getMessage());
		} finally {
			DB.closeStatement(ps);
		}
	}

	@Override
	public Lancamento findById(Integer id) {
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			ps = conn.prepareStatement("SELECT l.*, t.id AS tipoId, t.descricao AS tipoDescricao "
				   					 + "FROM lancamento l "
				   					 + "JOIN tipomovimento t ON l.tipoid = t.id "
				   					 + "WHERE l.id = ?");
			
			ps.setInt(1, id);
			rs = ps.executeQuery();
			
			if (rs.next()) {
				Lancamento lancamento = instantiateLancamento(rs);
				return lancamento;
			}
			return null;
		} catch (SQLException sqle) {
			throw new DbException(sqle.getMessage());
		} finally {
			DB.closeResultSet(rs);
			DB.closeStatement(ps);
		}
	}

	@Override
	public List<Lancamento> findByPeriod(Date dataInicio, Date dataFim){
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		try {
			ps = conn.prepareStatement("SELECT l.*, t.id AS tipoId, t.descricao AS tipoDescricao "
				    				 + "FROM lancamento l "
				    				 + "JOIN tipomovimento t ON l.tipoid = t.id "
				    				 + "WHERE l.data BETWEEN ? AND ?");
			ps.setDate(1, new java.sql.Date(dataInicio.getTime()));
			ps.setDate(2, new java.sql.Date(dataFim.getTime()));
			rs = ps.executeQuery();
			
			List<Lancamento> listaLancamento = new ArrayList<>();
			
			while(rs.next()) {
				Lancamento lancamento = instantiateLancamento(rs);
				listaLancamento.add(lancamento);
			}
			return listaLancamento;
		} catch (SQLException sqle) {
			throw new DbException(sqle.getMessage());
		} finally {
			DB.closeResultSet(rs);
			DB.closeStatement(ps);
		}
	}
	
	@Override
	public List<Lancamento> findAll() {
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		try {
			ps = conn.prepareStatement("SELECT l.*, t.id AS tipoId, t.descricao AS tipoDescricao "
				    	             + "FROM lancamento l "
				    	             + "JOIN tipomovimento t ON l.tipoid = t.id");
			rs = ps.executeQuery();
			
			List<Lancamento> listaLancamento = new ArrayList<>();
			
			while(rs.next()) {
				Lancamento lancamento = instantiateLancamento(rs);
				listaLancamento.add(lancamento);
			}
			return listaLancamento;
		} catch (SQLException sqle) {
			throw new DbException(sqle.getMessage());
		} finally {
			DB.closeResultSet(rs);
		    DB.closeStatement(ps);
		}
	}

	private Lancamento instantiateLancamento(ResultSet rs) throws SQLException {
		Lancamento lancamento = new Lancamento();
		
		lancamento.setId(rs.getInt("id"));
		lancamento.setData(rs.getDate("data"));
		lancamento.setTipo(new TipoMovimento(rs.getInt("tipoId"), rs.getString("tipoDescricao")));
		lancamento.setDescricao(rs.getString("descricao"));
		lancamento.setValor(new Valor(rs.getDouble("valor")));
		lancamento.setFormaPagamento(
				FormaPagamento.valueOf(rs.getString("formaPagamento"))
		);
		lancamento.setQuantidadeParcelas(rs.getInt("quantidadeParcelas"));
		lancamento.setVencimento(rs.getDate("vencimento"));
		lancamento.setDebitado(rs.getBoolean("debitado"));
		
		return lancamento;
	}
}