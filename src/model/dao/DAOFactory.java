package model.dao;

import db.DB;
import model.dao.implement.LancamentoDAOJDBC;
import model.dao.implement.TipoMovimentoDAOJDBC;

public class DAOFactory {
	public static LancamentoDAO createLancamentoDAO() {
		return new LancamentoDAOJDBC(DB.getConnection());
	}
	public static TipoMovimentoDAO createTipoMovimentoDAO() {
		return new TipoMovimentoDAOJDBC(DB.getConnection());
	}
}