package org.example.dao;

import org.example.factory.ConnectionManager;
import org.example.model.Transacao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransacaoDAOImpl implements TransacaoDAO {

    private Connection conn;

    public TransacaoDAOImpl() {
        this.conn = ConnectionManager.getInstance().getConnection();
    }

    @Override
    public void inserir(Transacao transacao) throws SQLException {
        String sql = "INSERT INTO transacao (cartao_id, data, descricao, valor, status) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, transacao.getCartaoId());
            stmt.setTimestamp(2, Timestamp.valueOf(transacao.getData()));
            stmt.setString(3, transacao.getDescricao());
            stmt.setDouble(4, transacao.getValor());
            stmt.setString(5, transacao.getStatus());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    transacao.setId(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Transacao buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM transacao WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Transacao t = new Transacao();
                    t.setId(rs.getInt("id"));
                    t.setCartaoId(rs.getInt("cartao_id"));
                    t.setData(rs.getTimestamp("data").toLocalDateTime());
                    t.setDescricao(rs.getString("descricao"));
                    t.setValor(rs.getDouble("valor"));
                    t.setStatus(rs.getString("status"));
                    return t;
                }
            }
        }
        return null;
    }

    @Override
    public List<Transacao> listarTodas() throws SQLException {
        List<Transacao> transacoes = new ArrayList<>();
        String sql = "SELECT * FROM transacao";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Transacao t = new Transacao();
                t.setId(rs.getInt("id"));
                t.setCartaoId(rs.getInt("cartao_id"));
                t.setData(rs.getTimestamp("data").toLocalDateTime());
                t.setDescricao(rs.getString("descricao"));
                t.setValor(rs.getDouble("valor"));
                t.setStatus(rs.getString("status"));
                transacoes.add(t);
            }
        }
        return transacoes;
    }
}
