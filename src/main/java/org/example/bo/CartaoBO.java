package org.example.bo;

import org.example.dao.CartaoDAO;
import org.example.exception.RegraNegocioException;
import org.example.model.Cartao;
import org.example.model.Cliente;

import java.sql.SQLException;
import java.util.UUID;

public class CartaoBO {

    private CartaoDAO cartaoDAO;

    public CartaoBO(CartaoDAO cartaoDAO) {
        this.cartaoDAO = cartaoDAO;
    }

    public void solicitarCartao(Cliente cliente, String bandeira) throws RegraNegocioException, SQLException {
        double renda = cliente.getRenda();
        double limite;

        // 1. Validar renda mínima
        if (bandeira.equalsIgnoreCase("Visa")) {
            if (renda < 1500) {
                throw new RegraNegocioException("Renda insuficiente para solicitar cartão Visa (mínimo R$ 1500).");
            }
            limite = renda * 2;
        } else if (bandeira.equalsIgnoreCase("Mastercard")) {
            if (renda < 2000) {
                throw new RegraNegocioException("Renda insuficiente para solicitar cartão Mastercard (mínimo R$ 2000).");
            }
            limite = renda * 2.5;
        } else {
            throw new RegraNegocioException("Bandeira inválida. Use Visa ou Mastercard.");
        }

        // 2. Gerar número de cartão aleatório (UUID simplificado)
        String numeroCartao = UUID.randomUUID().toString().substring(0, 16);

        // 3. Criar o cartão com limite total e disponível iguais
        Cartao cartao = new Cartao(numeroCartao, bandeira, limite, limite, cliente.getId());

        // 4. Salvar no banco
        cartaoDAO.salvar(cartao);
    }
}
