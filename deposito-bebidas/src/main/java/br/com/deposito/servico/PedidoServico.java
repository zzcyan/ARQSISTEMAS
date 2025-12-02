package br.com.deposito.servico;

import br.com.deposito.dominio.*;
import br.com.deposito.pagamento.Pagamento;
import br.com.deposito.pagamento.PagamentoFactory;
import br.com.deposito.repositorio.RepositorioPedido;
import br.com.deposito.util.Logger;
import java.util.List;
import java.util.Optional;

// Servico com regras de negocio de Pedido (Dependency Inversion - SOLID)
public class PedidoServico {

    private final RepositorioPedido repositorio;
    private final ProdutoServico produtoServico;
    private final Logger logger = Logger.getInstancia();

    public PedidoServico(RepositorioPedido repositorio, ProdutoServico produtoServico) {
        this.repositorio = repositorio;
        this.produtoServico = produtoServico;
    }

    public Pedido criarPedido() {
        Pedido pedido = new Pedido();
        repositorio.salvar(pedido);
        logger.sucesso("Pedido #" + pedido.getId() + " criado com sucesso");
        return pedido;
    }

    public void adicionarItem(Long pedidoId, Long produtoId, int quantidade) {
        if (quantidade <= 0) {
            logger.erro("Quantidade deve ser maior que zero. Valor informado: " + quantidade);
            throw new IllegalArgumentException("Quantidade deve ser maior que zero. Valor informado: " + quantidade);
        }

        Pedido pedido = repositorio.buscarPorId(pedidoId)
                .orElseThrow(() -> {
                    logger.erro("Pedido nao encontrado com ID: " + pedidoId);
                    return new IllegalArgumentException("Pedido nao encontrado com ID: " + pedidoId);
                });

        if (pedido.getStatus() == StatusPedido.PAGO) {
            logger.erro("Nao e possivel adicionar itens: o Pedido #" + pedidoId + " ja foi pago");
            throw new IllegalStateException("Nao e possivel adicionar itens: o Pedido #" + pedidoId + " ja foi pago");
        }

        Produto produto = produtoServico.buscarPorId(produtoId)
                .orElseThrow(() -> {
                    logger.erro("Produto nao encontrado com ID: " + produtoId);
                    return new IllegalArgumentException("Produto nao encontrado com ID: " + produtoId);
                });

        if (produto.getEstoque() < quantidade) {
            String mensagem = String.format(
                "Estoque insuficiente para '%s'. Disponivel: %d, Solicitado: %d",
                produto.getNome(), produto.getEstoque(), quantidade
            );
            logger.erro(mensagem);
            throw new IllegalArgumentException(mensagem);
        }

        ItemPedido item = new ItemPedido(produto, quantidade);
        pedido.adicionarItem(item);

        logger.info("Item adicionado ao Pedido #" + pedidoId + ": " + quantidade + "x " + produto.getNome());
    }

    public void pagarPedido(Long pedidoId, TipoPagamento tipoPagamento) {
        Pedido pedido = repositorio.buscarPorId(pedidoId)
                .orElseThrow(() -> {
                    logger.erro("Pedido nao encontrado com ID: " + pedidoId + ". Verifique se o ID esta correto.");
                    return new IllegalArgumentException("Pedido nao encontrado com ID: " + pedidoId + ". Verifique se o ID esta correto.");
                });

        if (pedido.getStatus() == StatusPedido.PAGO) {
            logger.erro("O Pedido #" + pedidoId + " ja foi pago anteriormente. Nao e possivel pagar novamente.");
            throw new IllegalStateException("O Pedido #" + pedidoId + " ja foi pago anteriormente. Nao e possivel pagar novamente.");
        }

        if (pedido.getItens().isEmpty()) {
            logger.erro("O Pedido #" + pedidoId + " nao possui itens. Adicione produtos antes de pagar.");
            throw new IllegalStateException("O Pedido #" + pedidoId + " nao possui itens. Adicione produtos antes de pagar.");
        }

        // Usa Factory para criar o pagamento (Strategy Pattern)
        Pagamento pagamento = PagamentoFactory.criarPagamento(tipoPagamento);
        pagamento.processar(pedido.getTotal());

        // Baixa estoque de cada item do pedido
        for (ItemPedido item : pedido.getItens()) {
            produtoServico.baixarEstoque(
                    item.getProduto().getId(),
                    item.getQuantidade()
            );
        }

        pedido.setPagamento(pagamento);
        pedido.setStatus(StatusPedido.PAGO);

        logger.sucesso("Pedido #" + pedidoId + " pago com sucesso via " + tipoPagamento + "!");
    }

    public Optional<Pedido> buscarPorId(Long id) {
        return repositorio.buscarPorId(id);
    }

    public List<Pedido> listarTodos() {
        return repositorio.listarTodos();
    }
}
