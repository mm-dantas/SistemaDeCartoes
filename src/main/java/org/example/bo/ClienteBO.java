package org.example.bo;

import org.example.dao.ClienteDAO;
import org.example.exception.RegraNegocioException;
import org.example.model.Cliente;

import java.sql.SQLException;

public class ClienteBO {
    private ClienteDAO clienteDAO;

    public ClienteBO(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    public void cadastrarCliente(Cliente cliente) throws SQLException, RegraNegocioException {
        if (clienteDAO.buscarPorCpf(cliente.getCpf()).isPresent()) {
            throw new RegraNegocioException("Já existe um cliente com este CPF: " + cliente.getCpf());
        }
        if (clienteDAO.buscarPorEmail(cliente.getEmail()).isPresent()) {
            throw new RegraNegocioException("Já existe um cliente com este e-mail: " + cliente.getEmail());
        }

        clienteDAO.cadastrar(cliente);
    }

    public Cliente buscarClientePorCpf(String cpf) throws RegraNegocioException {
        try {
            return clienteDAO.buscarPorCpf(cpf)
                    .orElseThrow(() -> new RegraNegocioException("Cliente com CPF " + cpf + " não encontrado!"));
        } catch (SQLException e) {
            throw new RegraNegocioException("Erro ao buscar cliente: " + e.getMessage());
        }
    }

}
