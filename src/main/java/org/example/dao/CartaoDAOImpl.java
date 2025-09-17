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

}
