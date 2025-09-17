package org.example.dao;

import org.example.model.Cliente;
import java.sql.SQLException;
import java.util.Optional; // Para lidar com retornos que podem ser nulos

public interface ClienteDAO {
    void cadastrar(Cliente cliente) throws SQLException;
    Optional<Cliente> buscarPorCpf(String cpf) throws SQLException;
    Optional<Object> buscarPorEmail(String email) throws SQLException;
}