package br.com.deposito.controlador;

import br.com.deposito.dominio.Pedido;
import br.com.deposito.dominio.Produto;
import br.com.deposito.dominio.StatusPedido;
import br.com.deposito.dominio.TipoPagamento;
import br.com.deposito.servico.PedidoServico;
import br.com.deposito.servico.ProdutoServico;
import br.com.deposito.util.Logger;
import java.util.List;
import java.util.Scanner;

// Controlador para interacao com usuario nas operacoes de Pedido
public class PedidoControlador {

    private final PedidoServico pedidoServico;
    private final ProdutoServico produtoServico;
    private final Scanner scanner;
    private final Logger logger = Logger.getInstancia();

    public PedidoControlador(PedidoServico pedidoServico, ProdutoServico produtoServico, Scanner scanner) {
        this.pedidoServico = pedidoServico;
        this.produtoServico = produtoServico;
        this.scanner = scanner;
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n========================================");
            System.out.println("          MENU DE PEDIDOS");
            System.out.println("========================================");
            System.out.println("1. Criar novo pedido");
            System.out.println("2. Pagar pedido");
            System.out.println("3. Listar todos os pedidos");
            System.out.println("0. Voltar ao menu principal");
            System.out.println("========================================");
            System.out.print("Escolha uma opcao: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1 -> criarPedido();
                case 2 -> pagarPedido();
                case 3 -> listarPedidos();
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> logger.erro("Opcao invalida!");
            }
        } while (opcao != 0);
    }

    private void criarPedido() {
        System.out.println("\n--- Criar Novo Pedido ---");

        List<Produto> produtos = produtoServico.listarTodos();
        if (produtos.isEmpty()) {
            logger.erro("Nenhum produto cadastrado. Cadastre produtos primeiro.");
            return;
        }

        Pedido pedido = pedidoServico.criarPedido();

        boolean adicionarMais = true;
        while (adicionarMais) {
            System.out.println("\nProdutos disponiveis:");
            for (Produto produto : produtos) {
                System.out.println(produto);
            }

            System.out.print("\nID do produto: ");
            Long produtoId = lerLong();

            System.out.print("Quantidade: ");
            int quantidade = lerInteiro();

            try {
                pedidoServico.adicionarItem(pedido.getId(), produtoId, quantidade);
            } catch (Exception e) {
                // erro ja foi logado no servico
            }

            System.out.print("\nAdicionar mais itens? (S/N): ");
            String resposta = scanner.nextLine().trim().toUpperCase();
            adicionarMais = resposta.equals("S");
        }

        System.out.println("\n" + pedido);

        System.out.print("\nDeseja pagar agora? (S/N): ");
        String resposta = scanner.nextLine().trim().toUpperCase();
        if (resposta.equals("S")) {
            processarPagamento(pedido.getId());
        }
    }

    private void pagarPedido() {
        System.out.println("\n--- Pagar Pedido ---");

        List<Pedido> pedidosAbertos = pedidoServico.listarTodos().stream()
                .filter(p -> p.getStatus() == StatusPedido.ABERTO)
                .toList();

        if (pedidosAbertos.isEmpty()) {
            System.out.println("Nenhum pedido aberto para pagar.");
            return;
        }

        System.out.println("Pedidos abertos:");
        for (Pedido pedido : pedidosAbertos) {
            System.out.println(pedido);
            System.out.println("----------------------------------------");
        }

        System.out.print("ID do pedido: ");
        Long pedidoId = lerLong();

        processarPagamento(pedidoId);
    }

    private void processarPagamento(Long pedidoId) {
        System.out.println("\nForma de pagamento:");
        System.out.println("1. PIX");
        System.out.println("2. CARTAO");
        System.out.print("Escolha: ");

        int opcaoPagamento = lerInteiro();

        TipoPagamento tipoPagamento = switch (opcaoPagamento) {
            case 1 -> TipoPagamento.PIX;
            case 2 -> TipoPagamento.CARTAO;
            default -> {
                logger.erro("Opcao invalida!");
                yield null;
            }
        };

        if (tipoPagamento != null) {
            try {
                pedidoServico.pagarPedido(pedidoId, tipoPagamento);
            } catch (Exception e) {
                // erro ja foi logado no servico
            }
        }
    }

    private void listarPedidos() {
        System.out.println("\n--- Lista de Pedidos ---");
        List<Pedido> pedidos = pedidoServico.listarTodos();

        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido registrado.");
            return;
        }

        for (Pedido pedido : pedidos) {
            System.out.println(pedido);
            System.out.println("----------------------------------------");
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
}
