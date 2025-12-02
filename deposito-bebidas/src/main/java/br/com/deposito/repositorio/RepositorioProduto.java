package br.com.deposito.repositorio;

import br.com.deposito.dominio.Produto;
import java.util.List;
import java.util.Optional;

// Interface para acesso a dados de Produto (Dependency Inversion - SOLID)
public interface RepositorioProduto {

    Produto salvar(Produto produto);

    Optional<Produto> buscarPorId(Long id);

    List<Produto> listarTodos();
}
