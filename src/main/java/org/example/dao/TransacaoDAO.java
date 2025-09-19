package org.example.dao;

import org.example.model.Transacao;

import java.sql.SQLException;
import java.util.List;

public interface TransacaoDAO {
    void inserir(Transacao transacao) throws SQLException;
    Transacao buscarPorId(int id) throws SQLException;
    List<Transacao> listarTodas() throws SQLException;

}
