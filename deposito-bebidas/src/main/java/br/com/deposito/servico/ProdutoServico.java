package br.com.deposito.servico;

import br.com.deposito.dominio.Categoria;
import br.com.deposito.dominio.Produto;
import br.com.deposito.repositorio.RepositorioProduto;
import br.com.deposito.util.Logger;
import java.util.List;
import java.util.Optional;

// Servico com regras de negocio de Produto (Dependency Inversion - SOLID)
public class ProdutoServico {

    private final RepositorioProduto repositorio;
    private final CategoriaServico categoriaServico;
    private final Logger logger = Logger.getInstancia();

    public ProdutoServico(RepositorioProduto repositorio, CategoriaServico categoriaServico) {
        this.repositorio = repositorio;
        this.categoriaServico = categoriaServico;
    }

    public Produto cadastrar(String nome, Long categoriaId, double preco, int estoqueInicial) {
        if (nome == null || nome.trim().isEmpty()) {
            logger.erro("Nome do produto nao pode ser vazio");
            throw new IllegalArgumentException("Nome do produto nao pode ser vazio");
        }

        Categoria categoria = categoriaServico.buscarPorId(categoriaId)
                .orElseThrow(() -> {
                    logger.erro("Categoria nao encontrada com ID: " + categoriaId + ". Cadastre a categoria primeiro.");
                    return new IllegalArgumentException("Categoria nao encontrada com ID: " + categoriaId + ". Cadastre a categoria primeiro.");
                });

        if (preco < 0) {
            logger.erro("Preco nao pode ser negativo. Valor informado: " + preco);
            throw new IllegalArgumentException("Preco nao pode ser negativo. Valor informado: " + preco);
        }

        if (estoqueInicial < 0) {
            logger.erro("Estoque inicial nao pode ser negativo. Valor informado: " + estoqueInicial);
            throw new IllegalArgumentException("Estoque inicial nao pode ser negativo. Valor informado: " + estoqueInicial);
        }

        Produto produto = new Produto(nome, categoria, preco, estoqueInicial);
        Produto salvo = repositorio.salvar(produto);
        logger.sucesso("Produto cadastrado: " + salvo.getNome() + " na categoria " + categoria.getNome());
        return salvo;
    }

    public void adicionarEstoque(Long produtoId, int quantidade) {
        if (quantidade <= 0) {
            logger.erro("Quantidade deve ser maior que zero. Valor informado: " + quantidade);
            throw new IllegalArgumentException("Quantidade deve ser maior que zero. Valor informado: " + quantidade);
        }

        Produto produto = buscarPorId(produtoId)
                .orElseThrow(() -> {
                    logger.erro("Produto nao encontrado com ID: " + produtoId);
                    return new IllegalArgumentException("Produto nao encontrado com ID: " + produtoId);
                });

        produto.setEstoque(produto.getEstoque() + quantidade);
        logger.sucesso("Estoque atualizado. Novo estoque de " + produto.getNome() + ": " + produto.getEstoque() + " unidades");
    }

    public void baixarEstoque(Long produtoId, int quantidade) {
        Produto produto = buscarPorId(produtoId)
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

        produto.setEstoque(produto.getEstoque() - quantidade);
        logger.info("Baixa de estoque: " + quantidade + " unidades de " + produto.getNome());
    }

    public Optional<Produto> buscarPorId(Long id) {
        return repositorio.buscarPorId(id);
    }

    public List<Produto> listarTodos() {
        return repositorio.listarTodos();
    }

    public CategoriaServico getCategoriaServico() {
        return categoriaServico;
    }
}
