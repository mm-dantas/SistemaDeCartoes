package org.example.dao;

import org.example.model.Cartao;
import java.sql.SQLException;

public interface CartaoDAO {
    void salvar(Cartao cartao) throws SQLException;
}