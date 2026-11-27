package com.joao.sistemafarmacia.dao;

import com.joao.sistemafarmacia.model.Insumo;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Joao
 */
public class InsumoDAO extends DAO<Insumo> {

    private static final String CREATE = "INSERT INTO insumo (nome, valor, quantidade, minimo) VALUES (?, ?, ?, ?)";
    private static final String READ = "SELECT * FROM insumo";
    private static final String UPDATE = "UPDATE insumo SET nome=?, valor=?, quantidade=?, minimo=? WHERE insumo_id=?";
    private static final String DELETE = "DELETE FROM insumo WHERE insumo_id=?";

    private static InsumoDAO instance;

    private InsumoDAO() {
        super(CREATE, READ, UPDATE, DELETE);
    }

    public static InsumoDAO getInstance() {
        if (instance == null) {
            instance = new InsumoDAO();
        }
        return instance;
    }

    @Override
    protected void preencherPrepareStatement(PreparedStatement stmt, Insumo entidade) throws SQLException {
        stmt.setString(1, entidade.getNome());
        stmt.setDouble(2, entidade.getValor());
        stmt.setDouble(3, entidade.getQuantidade());
        stmt.setDouble(4, entidade.getMinimo());
    }

    @Override
    protected Insumo mapear(ResultSet rs) throws SQLException {
        Insumo insumo = new Insumo();
        insumo.setId(rs.getLong("insumo_id"));
        insumo.setNome(rs.getString("nome"));
        insumo.setValor(rs.getDouble("valor"));
        insumo.setQuantidade(rs.getDouble("quantidade"));
        insumo.setMinimo(rs.getDouble("minimo"));
        return insumo;
    }

    public void darBaixa(Long id, double quantidade) {
        try {
            PreparedStatement stmt = CONN.prepareStatement("UPDATE insumo SET quantidade = quantidade - ? WHERE insumo_id=?");
            stmt.setDouble(1, quantidade);
            stmt.setLong(2, id);
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Não foi possível dar baixa no estoque do insumo", e);
        }
    }

    public void darEntrada(Long id, double quantidade) {
        try {
            PreparedStatement stmt = CONN.prepareStatement("UPDATE insumo SET quantidade = quantidade + ? WHERE insumo_id=?");
            stmt.setDouble(1, quantidade);
            stmt.setLong(2, id);
            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Não foi possível dar entrada no estoque do insumo", e);
        }
    }

    public List<Insumo> buscarPorNome(String nome) {
        try {
            PreparedStatement stmt = CONN.prepareStatement("SELECT * FROM insumo WHERE nome ILIKE ?");
            stmt.setString(1, "%" + nome + "%");
            ResultSet rs = stmt.executeQuery();
            return mapearLista(rs);
        } catch (SQLException e) {
            throw new RuntimeException("Não foi possível buscar insumos pelo nome", e);
        }
    }

    public List<Insumo> buscarEstoqueMinimo() {
        try {
            PreparedStatement stmt = CONN.prepareStatement("SELECT * FROM insumo WHERE quantidade <= minimo");
            ResultSet rs = stmt.executeQuery();
            return mapearLista(rs);
        } catch (SQLException e) {
            throw new RuntimeException("Não foi possível buscar os insumos em estoque mínimo", e);
        }
    }

}
