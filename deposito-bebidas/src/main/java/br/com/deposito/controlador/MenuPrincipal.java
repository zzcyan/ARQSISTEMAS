package br.com.deposito.controlador;

import br.com.deposito.util.Logger;
import java.util.Scanner;

// Menu principal que gerencia a navegacao entre os submenus
public class MenuPrincipal {

    private final Scanner scanner;
    private final CategoriaControlador categoriaControlador;
    private final ProdutoControlador produtoControlador;
    private final PedidoControlador pedidoControlador;
    private final Logger logger = Logger.getInstancia();

    public MenuPrincipal(CategoriaControlador categoriaControlador,
                         ProdutoControlador produtoControlador,
                         PedidoControlador pedidoControlador,
                         Scanner scanner) {
        this.scanner = scanner;
        this.categoriaControlador = categoriaControlador;
        this.produtoControlador = produtoControlador;
        this.pedidoControlador = pedidoControlador;
    }

    public void iniciar() {
        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("\n========================================");
        System.out.println("   Sistema encerrado. Ate logo!");
        System.out.println("========================================");
    }

    private void exibirMenuPrincipal() {
        System.out.println("\n========================================");
        System.out.println("    DEPOSITO DE BEBIDAS - MENU");
        System.out.println("========================================");
        System.out.println("1. Gerenciar Categorias");
        System.out.println("2. Gerenciar Produtos");
        System.out.println("3. Gerenciar Pedidos");
        System.out.println("0. Sair");
        System.out.println("========================================");
        System.out.print("Escolha uma opcao: ");
    }

    private int lerOpcao() {
        try {
            String linha = scanner.nextLine();
            return Integer.parseInt(linha);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void processarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> categoriaControlador.exibirMenu();
            case 2 -> produtoControlador.exibirMenu();
            case 3 -> pedidoControlador.exibirMenu();
            case 0 -> { }
            default -> logger.erro("Opcao invalida! Por favor, escolha uma opcao do menu.");
        }
    }
}
