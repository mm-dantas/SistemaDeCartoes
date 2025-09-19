package org.example.bo;

import org.example.dao.CartaoDAOImpl;
import org.example.dao.TransacaoDAOImpl;
import org.example.exception.RegraNegocioException;
import org.example.model.Cartao;
import org.example.model.Transacao;

import java.time.LocalDateTime;

public class TransacaoBO {

    private TransacaoDAOImpl transacaoDAO;
    private CartaoDAOImpl cartaoDAO;

    public TransacaoBO(TransacaoDAOImpl transacaoDAO, CartaoDAOImpl cartaoDAO) {
        this.transacaoDAO = transacaoDAO;
        this.cartaoDAO = cartaoDAO;
    }

    public void registrarCompra(int cartaoId, double valor, String descricao) throws RegraNegocioException {

        if (valor <= 0) {
            throw new RegraNegocioException("O valor da compra deve ser maior que 0.");
        }

        try {
            Cartao cartao = cartaoDAO.buscarPorId(cartaoId);
            if (cartao == null) {
                throw new RegraNegocioException("Cartão não encontrado.");
            }

            if (valor > cartao.getLimiteDisponivel()) {
                throw new RegraNegocioException("Limite insuficiente para esta compra.");
            }

            Transacao transacao = new Transacao();
            transacao.setCartaoId(cartaoId);
            transacao.setValor(valor);
            transacao.setDescricao(descricao);
            transacao.setData(LocalDateTime.now());
            transacao.setStatus("ABERTA");

            transacaoDAO.inserir(transacao);

            double novoLimite = cartao.getLimiteDisponivel() - valor;
            cartao.setLimiteDisponivel(novoLimite);
            cartaoDAO.atualizar(cartao);

        } catch (Exception e) {
            // Converter qualquer erro de banco em regra de negócio
            throw new RegraNegocioException("Erro ao registrar a compra: " + e.getMessage());
        }
    }
}
