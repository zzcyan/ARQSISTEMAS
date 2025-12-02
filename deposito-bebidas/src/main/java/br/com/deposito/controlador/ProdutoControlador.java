package br.com.deposito.controlador;

import br.com.deposito.dominio.Categoria;
import br.com.deposito.dominio.Produto;
import br.com.deposito.servico.ProdutoServico;
import br.com.deposito.util.Logger;
import java.util.List;
import java.util.Scanner;

// Controlador para interacao com usuario nas operacoes de Produto
public class ProdutoControlador {

    private final ProdutoServico produtoServico;
    private final Scanner scanner;
    private final Logger logger = Logger.getInstancia();

    public ProdutoControlador(ProdutoServico produtoServico, Scanner scanner) {
        this.produtoServico = produtoServico;
        this.scanner = scanner;
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n========================================");
            System.out.println("         MENU DE PRODUTOS");
            System.out.println("========================================");
            System.out.println("1. Cadastrar novo produto");
            System.out.println("2. Adicionar estoque a produto");
            System.out.println("3. Listar todos os produtos");
            System.out.println("0. Voltar ao menu principal");
            System.out.println("========================================");
            System.out.print("Escolha uma opcao: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1 -> cadastrarProduto();
                case 2 -> adicionarEstoque();
                case 3 -> listarProdutos();
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> logger.erro("Opcao invalida! Por favor, escolha uma opcao do menu.");
            }
        } while (opcao != 0);
    }

    private void cadastrarProduto() {
        System.out.println("\n--- Cadastro de Produto ---");

        List<Categoria> categorias = produtoServico.getCategoriaServico().listarTodas();
        if (categorias.isEmpty()) {
            logger.erro("Nenhuma categoria cadastrada. Cadastre uma categoria primeiro no menu de Categorias.");
            return;
        }

        System.out.println("\nCategorias disponiveis:");
        for (Categoria categoria : categorias) {
            System.out.println(categoria);
        }

        System.out.print("\nNome do produto: ");
        String nome = scanner.nextLine();

        System.out.print("ID da categoria: ");
        Long categoriaId = lerLong();

        System.out.print("Preco (use ponto ou virgula para decimais): ");
        double preco = lerDouble();

        System.out.print("Estoque inicial: ");
        int estoque = lerInteiro();

        try {
            produtoServico.cadastrar(nome, categoriaId, preco, estoque);
        } catch (IllegalArgumentException e) {
            // erro ja foi logado no servico
        }
    }

    private void adicionarEstoque() {
        System.out.println("\n--- Adicionar Estoque ---");

        List<Produto> produtos = produtoServico.listarTodos();
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        System.out.println("\nProdutos cadastrados:");
        for (Produto produto : produtos) {
            System.out.println(produto);
        }

        System.out.print("\nID do produto: ");
        Long id = lerLong();

        System.out.print("Quantidade a adicionar: ");
        int quantidade = lerInteiro();

        try {
            produtoServico.adicionarEstoque(id, quantidade);
        } catch (IllegalArgumentException e) {
            // erro ja foi logado no servico
        }
    }

    private void listarProdutos() {
        System.out.println("\n--- Lista de Produtos ---");
        List<Produto> produtos = produtoServico.listarTodos();

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        for (Produto produto : produtos) {
            System.out.println(produto);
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

    private Long lerLong() {
        try {
            String linha = scanner.nextLine();
            return Long.parseLong(linha);
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    private double lerDouble() {
        try {
            String linha = scanner.nextLine();
            return Double.parseDouble(linha.replace(",", "."));
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
