package br.com.deposito.controlador;

import br.com.deposito.dominio.Categoria;
import br.com.deposito.servico.CategoriaServico;
import br.com.deposito.util.Logger;
import java.util.List;
import java.util.Scanner;

// Controlador para interacao com usuario nas operacoes de Categoria
public class CategoriaControlador {

    private final CategoriaServico categoriaServico;
    private final Scanner scanner;
    private final Logger logger = Logger.getInstancia();

    public CategoriaControlador(CategoriaServico categoriaServico, Scanner scanner) {
        this.categoriaServico = categoriaServico;
        this.scanner = scanner;
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n========================================");
            System.out.println("        MENU DE CATEGORIAS");
            System.out.println("========================================");
            System.out.println("1. Cadastrar nova categoria");
            System.out.println("2. Listar todas as categorias");
            System.out.println("0. Voltar ao menu principal");
            System.out.println("========================================");
            System.out.print("Escolha uma opcao: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1 -> cadastrarCategoria();
                case 2 -> listarCategorias();
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> logger.erro("Opcao invalida! Por favor, escolha uma opcao do menu.");
            }
        } while (opcao != 0);
    }

    private void cadastrarCategoria() {
        System.out.println("\n--- Cadastro de Categoria ---");

        System.out.print("Nome da categoria: ");
        String nome = scanner.nextLine();

        System.out.print("Descricao (opcional, pressione Enter para pular): ");
        String descricao = scanner.nextLine();
        if (descricao.trim().isEmpty()) {
            descricao = null;
        }

        try {
            categoriaServico.cadastrar(nome, descricao);
        } catch (IllegalArgumentException e) {
            // erro ja foi logado no servico
        }
    }

    private void listarCategorias() {
        System.out.println("\n--- Lista de Categorias ---");
        List<Categoria> categorias = categoriaServico.listarTodas();

        if (categorias.isEmpty()) {
            System.out.println("Nenhuma categoria cadastrada.");
            return;
        }

        for (Categoria categoria : categorias) {
            System.out.println(categoria);
        }
    }

    private int lerInteiro() {
        try {
            String linha = scanner.nextLine();
            return Integer.parseInt(linha);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
