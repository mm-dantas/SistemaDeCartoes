package org.example.exception;

public class  RegraNegocioException extends Exception {

    // Construtor que recebe a mensagem de erro.
    public RegraNegocioException(String message) {
        super(message); // Passa a mensagem para a classe pai (Exception).
    }
}
