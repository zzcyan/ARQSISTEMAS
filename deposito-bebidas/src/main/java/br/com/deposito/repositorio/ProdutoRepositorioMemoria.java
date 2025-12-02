package br.com.deposito.repositorio;

import br.com.deposito.dominio.Produto;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Implementacao em memoria do repositorio de Produto
public class ProdutoRepositorioMemoria implements RepositorioProduto {

    private final List<Produto> produtos = new ArrayList<>();
    private Long proximoId = 1L;

    @Override
    public Produto salvar(Produto produto) {
        produto.setId(proximoId++);
        produtos.add(produto);
        return produto;
    }

    @Override
    public Optional<Produto> buscarPorId(Long id) {
        return produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Produto> listarTodos() {
        return new ArrayList<>(produtos);
    }
}
