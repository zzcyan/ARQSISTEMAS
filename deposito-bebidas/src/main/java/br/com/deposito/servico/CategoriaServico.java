package br.com.deposito.servico;

import br.com.deposito.dominio.Categoria;
import br.com.deposito.repositorio.RepositorioCategoria;
import br.com.deposito.util.Logger;
import java.util.List;
import java.util.Optional;

// Servico com regras de negocio de Categoria (Dependency Inversion - SOLID)
public class CategoriaServico {

    private final RepositorioCategoria repositorio;
    private final Logger logger = Logger.getInstancia();

    public CategoriaServico(RepositorioCategoria repositorio) {
        this.repositorio = repositorio;
    }

    public Categoria cadastrar(String nome, String descricao) {
        if (nome == null || nome.trim().isEmpty()) {
            logger.erro("Nome da categoria nao pode ser vazio");
            throw new IllegalArgumentException("Nome da categoria nao pode ser vazio");
        }

        Optional<Categoria> existente = repositorio.buscarPorNome(nome);
        if (existente.isPresent()) {
            logger.erro("Ja existe uma categoria com o nome: " + nome);
            throw new IllegalArgumentException("Ja existe uma categoria com o nome: " + nome);
        }

        Categoria categoria = new Categoria(nome, descricao);
        Categoria salva = repositorio.salvar(categoria);
        logger.sucesso("Categoria cadastrada: " + salva.getNome());
        return salva;
    }

    public Optional<Categoria> buscarPorId(Long id) {
        return repositorio.buscarPorId(id);
    }

    public Optional<Categoria> buscarPorNome(String nome) {
        return repositorio.buscarPorNome(nome);
    }

    public List<Categoria> listarTodas() {
        return repositorio.listarTodas();
    }
}
