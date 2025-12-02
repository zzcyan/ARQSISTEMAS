package br.com.deposito.dominio;

import br.com.deposito.pagamento.Pagamento;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {

    private Long id;
    private List<ItemPedido> itens;
    private StatusPedido status;
    private Pagamento pagamento;

    public Pedido() {
        this.itens = new ArrayList<>();
        this.status = StatusPedido.ABERTO;
    }

    public double getTotal() {
        return itens.stream()
                .mapToDouble(ItemPedido::getSubtotal)
                .sum();
    }

    public void adicionarItem(ItemPedido item) {
        if (status == StatusPedido.PAGO) {
            throw new IllegalStateException("Pedido ja foi pago, nao pode adicionar itens");
        }
        this.itens.add(item);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<ItemPedido> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Pedido #%d - Status: %s\n", id, status));
        for (ItemPedido item : itens) {
            sb.append("  ").append(item).append("\n");
        }
        sb.append(String.format("  Total: R$ %.2f", getTotal()));
        if (pagamento != null) {
            sb.append(String.format(" (Pago via %s)", pagamento.getTipo()));
        }
        return sb.toString();
    }
}
