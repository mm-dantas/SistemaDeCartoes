package org.example.dao;

import org.example.factory.ConnectionManager;
import org.example.model.Cliente;

import java.sql.*;
import java.util.Optional;

public class ClienteDAOImpl implements ClienteDAO {

    private Connection connection;

    public ClienteDAOImpl() {
        this.connection = ConnectionManager.getInstance().getConnection();
    }

    @Override
    public void cadastrar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO cliente (cpf, nome, email, renda) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, cliente.getCpf());
            stmt.setString(2, cliente.getNome());
            stmt.setString(3, cliente.getEmail());
            stmt.setDouble(4, cliente.getRenda());
            stmt.executeUpdate();

            // Pega o ID gerado
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                cliente.setId(rs.getInt(1));
            }
        }
    }



    @Override
    public Optional<Cliente> buscarPorCpf(String cpf) throws SQLException {
        String sql = "SELECT * FROM cliente WHERE cpf = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // O ponto crítico: pegar o ID do banco!
                Cliente cliente = new Cliente(
                        rs.getInt("id"),          // id do banco
                        rs.getString("cpf"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getDouble("renda")
                );
                return Optional.of(cliente);
            }
        }
        return Optional.empty();
    }


    public Optional<Object> buscarPorEmail(String email) throws SQLException {
        String sql = "SELECT * FROM cliente WHERE email = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getString("cpf"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getDouble("renda")
                );
                return Optional.of(cliente);
            }
        }
        return Optional.empty();
    }



}
