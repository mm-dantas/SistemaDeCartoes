package org.example.dao;

import org.example.factory.ConnectionManager;
import org.example.model.Cartao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CartaoDAOImpl implements CartaoDAO {

    private Connection connection;

    public CartaoDAOImpl() {
        this.connection = ConnectionManager.getInstance().getConnection();
    }

    @Override
    public void salvar(Cartao cartao) throws SQLException {
        String sql = "INSERT INTO cartao (numero, bandeira, limite_total, limite_disponivel, cliente_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, cartao.getNumero());
            stmt.setString(2, cartao.getBandeira());
            stmt.setDouble(3, cartao.getLimiteTotal());
            stmt.setDouble(4, cartao.getLimiteDisponivel());
            stmt.setInt(5, cartao.getClienteId());

            stmt.executeUpdate();

            // Recupera o ID gerado pelo banco
            var rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                cartao.setId(rs.getInt(1));
            }
        }
    }

    @Override
    public void atualizar(Cartao cartao) throws SQLException {
        String sql = "UPDATE cartao SET limite_disponivel = ? WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDouble(1, cartao.getLimiteDisponivel());
            stmt.setInt(2, cartao.getId());
            stmt.executeUpdate();
        }
    }

    @Override
    public Cartao buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM cartao WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Cartao c = new Cartao();
                    c.setId(rs.getInt("id"));
                    c.setNumero(rs.getString("numero"));
                    c.setBandeira(rs.getString("bandeira"));
                    c.setLimiteTotal(rs.getDouble("limite_total"));
                    c.setLimiteDisponivel(rs.getDouble("limite_disponivel"));
                    c.setClienteId(rs.getInt("cliente_id"));
                    return c;
                }
            }
        }
        return null;
    }



}
