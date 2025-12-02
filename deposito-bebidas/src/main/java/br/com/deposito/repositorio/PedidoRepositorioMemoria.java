package br.com.deposito.repositorio;

import br.com.deposito.dominio.Pedido;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Implementacao em memoria do repositorio de Pedido
public class PedidoRepositorioMemoria implements RepositorioPedido {

    private final List<Pedido> pedidos = new ArrayList<>();
    private Long proximoId = 1L;

    @Override
    public Pedido salvar(Pedido pedido) {
        if (pedido.getId() == null) {
            pedido.setId(proximoId++);
            pedidos.add(pedido);
        }
        return pedido;
    }

    @Override
    public Optional<Pedido> buscarPorId(Long id) {
        return pedidos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Pedido> listarTodos() {
        return new ArrayList<>(pedidos);
    }
}
