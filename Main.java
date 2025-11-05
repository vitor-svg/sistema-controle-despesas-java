// Classe principal do Sistema de Controle de Despesas
// Projeto: Sistema de Controle de Despesas FINAL
// Versão: 0.0.1
// Autor: victor
// Objetivo: Menu principal com as opções solicitadas e chamadas das funcionalidades.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE CONTROLE DE DESPESAS ===");
            System.out.println("1. Entrar Despesa");
            System.out.println("2. Anotar Pagamento");
            System.out.println("3. Listar Despesas em Aberto");
            System.out.println("4. Listar Despesas Pagas");
            System.out.println("5. Gerenciar Tipos de Despesa");
            System.out.println("6. Gerenciar Usuários");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> System.out.println("→ Entrar Despesa selecionado.");
                case 2 -> System.out.println("→ Anotar Pagamento selecionado.");
                case 3 -> System.out.println("→ Listar Despesas em Aberto selecionado.");
                case 4 -> System.out.println("→ Listar Despesas Pagas selecionado.");
                case 5 -> System.out.println("→ Gerenciar Tipos de Despesa selecionado.");
                case 6 -> System.out.println("→ Gerenciar Usuários selecionado.");
                case 0 -> System.out.println("Saindo do sistema...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
