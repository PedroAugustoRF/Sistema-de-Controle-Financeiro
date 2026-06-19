package model.dao.implement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.DB;
import db.DbException;
import db.DbIntegrityException;
import model.dao.TipoMovimentoDAO;
import model.entities.TipoMovimento;

public class TipoMovimentoDAOJDBC implements TipoMovimentoDAO {
	
	private Connection conn;

	public TipoMovimentoDAOJDBC(Connection conn) {
		this.conn = conn;
	}
	
	@Override
	public void insert(TipoMovimento tipo) {
		PreparedStatement ps = null;
		
		try {
			ps = conn.prepareStatement("INSERT INTO tipomovimento "
					                 + "(descricao) "
					                 + "VALUES "
					                 + "(?)",
									 Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, tipo.getDescricao());
			
			int linhasAfetadas = ps.executeUpdate();
			
			if (linhasAfetadas > 0) {
				ResultSet rs = ps.getGeneratedKeys();
				if (rs.next()) {
					int id = rs.getInt(1);
					tipo.setId(id);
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
	public void deleteById(Integer id) {
		PreparedStatement ps = null;
		
		try {
			ps = conn.prepareStatement("DELETE FROM tipomovimento "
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
	public TipoMovimento findById(Integer id) {
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			ps = conn.prepareStatement("SELECT * FROM tipomovimento "
									 + "WHERE id = ?");
			ps.setInt(1, id);
			rs = ps.executeQuery();
			
			if (rs.next()) {
				TipoMovimento tipoMovimento = instantiateTipoMovimento(rs);
				return tipoMovimento;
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
	public List<TipoMovimento> findAll() {
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		try {
			ps = conn.prepareStatement("SELECT * FROM tipomovimento "
									 + "ORDER BY descricao");
			rs = ps.executeQuery();
			
			List<TipoMovimento> listaTipoMovimento = new ArrayList<>();
			
			while(rs.next()) {
				TipoMovimento tipoMovimento = instantiateTipoMovimento(rs);
				listaTipoMovimento.add(tipoMovimento);
			}
			return listaTipoMovimento;
		} catch (SQLException sqle) {
			throw new DbException(sqle.getMessage());
		} finally {
			DB.closeResultSet(rs);
		    DB.closeStatement(ps);
		}
	}
	
	private TipoMovimento instantiateTipoMovimento(ResultSet rs) throws SQLException {
		TipoMovimento tipoMovimento = new TipoMovimento();

		tipoMovimento.setId(rs.getInt("id"));
		tipoMovimento.setDescricao(rs.getString("descricao"));
		
		return tipoMovimento;
	}
}