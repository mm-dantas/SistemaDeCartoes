package org.example;

import org.example.bo.ClienteBO;
import org.example.bo.CartaoBO;
import org.example.dao.ClienteDAOImpl;
import org.example.dao.CartaoDAOImpl;
import org.example.exception.RegraNegocioException;
import org.example.model.Cliente;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ClienteBO clienteBO = new ClienteBO(new ClienteDAOImpl());
        CartaoBO cartaoBO = new CartaoBO(new CartaoDAOImpl());

        System.out.println("=== Sistema de Clientes e Cartões ===");
        System.out.println("1 - Cadastrar Cliente");
        System.out.println("2 - Solicitar Cartão");
        System.out.println("3 - Registrar Compra (Transação)");
        System.out.print("Escolha uma opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine(); // consumir quebra de linha

        switch (opcao) {
            case 1:
                System.out.println("=== Cadastro de Cliente ===");

                System.out.print("Digite o CPF: ");
                String cpf = scanner.nextLine();

                System.out.print("Digite o nome: ");
                String nome = scanner.nextLine();

                System.out.print("Digite o email: ");
                String email = scanner.nextLine();

                System.out.print("Digite a renda: ");
                double renda = scanner.nextDouble();

                Cliente cliente = new Cliente(cpf, nome, email, renda);

                try {
                    clienteBO.cadastrarCliente(cliente);
                    System.out.println("Cliente cadastrado com sucesso!");
                } catch (RegraNegocioException e) {
                    System.out.println("Erro de regra de negócio: " + e.getMessage());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case 2:
                System.out.println("=== Solicitação de Cartão ===");

                System.out.print("Digite o CPF do cliente: ");
                String cpfBusca = scanner.nextLine();

                try {
                    Cliente clienteExistente = clienteBO.buscarClientePorCpf(cpfBusca);

                    System.out.print("Digite a bandeira do cartão (Visa/Mastercard): ");
                    String bandeira = scanner.nextLine();

                    cartaoBO.solicitarCartao(clienteExistente, bandeira);
                    System.out.println("Cartão solicitado com sucesso!");
                } catch (RegraNegocioException e) {
                    System.out.println("Erro de regra de negócio: " + e.getMessage());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;

            case 3:
                System.out.println("=== Registrar Compra ===");

                System.out.print("Digite o número do cartão: ");
                int numeroCartao = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Digite o valor da compra: ");
                double valor = scanner.nextDouble();
                scanner.nextLine();
                System.out.print("Digite a descrição da compra: ");
                String descricao = scanner.nextLine();

                try {
                    // Aqui chamamos o método do BO que fará toda a validação e registro
                    transacaoBO.registrarCompra(numeroCartao, valor, descricao);
                    System.out.println("Compra registrada com sucesso!");
                } catch (RegraNegocioException e) {
                    System.out.println("Erro de regra de negócio: " + e.getMessage());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;


            default:
                System.out.println("Opção inválida!");
        }

        scanner.close();
    }
}
