package br.com.deposito.repositorio;

import br.com.deposito.dominio.Pedido;
import java.util.List;
import java.util.Optional;

// Interface para acesso a dados de Pedido (Dependency Inversion - SOLID)
public interface RepositorioPedido {

    Pedido salvar(Pedido pedido);

    Optional<Pedido> buscarPorId(Long id);

    List<Pedido> listarTodos();
}
