/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.gerenciabanco;

/**
 *
 * @author LucianoFernandes
 */
import java.util.Scanner;

// Classe para os dados pessoais e operações bancárias
class ContaBanco {
    private String nome;
    private String sobrenome;
    private String cpf;
    private double saldo;

    // Construtor para inicializar os dados do cliente
    public ContaBanco(String nome, String sobrenome, String cpf) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.cpf = cpf;
        this.saldo = 0.0; // Saldo inicial é zero
    }

    // Método para consultar o saldo
    public void consultarSaldo() {
        System.out.println("---------------------------------");
        System.out.println("Cliente: " + nome + " " + sobrenome);
        System.out.println("CPF: " + cpf);
        System.out.printf("Saldo atual: R$ %.2f\n", saldo);
        System.out.println("---------------------------------");
    }

    // Método para realizar um depósito
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    // Método para realizar um saque
    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente para realizar o saque.");
        } else {
            System.out.println("Valor de saque inválido.");
        }
    }
}

// Classe principal que contém o método main e o menu
public class GerenciaBanco {

    // Método para exibição do menu
    public static void exibirMenu() {
        System.out.println("\n--- MENU DE OPERAÇÕES BANCÁRIAS ---");
        System.out.println("1 - Consultar Saldo");
        System.out.println("2 - Realizar Depósito");
        System.out.println("3 - Realizar Saque");
        System.out.println("4 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- BEM-VINDO AO GERENCIAMENTO BANCÁRIO ---");
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite seu sobrenome: ");
        String sobrenome = scanner.nextLine();

        System.out.print("Digite seu CPF: ");
        String cpf = scanner.nextLine();

        // Instanciação da classe ContaBanco
        ContaBanco conta = new ContaBanco(nome, sobrenome, cpf);

        int opcao;

        // Estrutura de repetição para o menu
        do {
            exibirMenu();
            opcao = scanner.nextInt();

            // Estrutura de decisão para as escolhas do usuário
            switch (opcao) {
                case 1:
                    conta.consultarSaldo();
                    break;
                case 2:
                    System.out.print("Digite o valor para depósito: ");
                    double valorDeposito = scanner.nextDouble();
                    conta.depositar(valorDeposito);
                    break;
                case 3:
                    System.out.print("Digite o valor para saque: ");
                    double valorSaque = scanner.nextDouble();
                    conta.sacar(valorSaque);
                    break;
                case 4:
                    System.out.println("Obrigado por utilizar nosso sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 4);

        scanner.close();
    }
}
