package br.com.deposito.repositorio;

import br.com.deposito.dominio.Categoria;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Implementacao em memoria do repositorio de Categoria
public class CategoriaRepositorioMemoria implements RepositorioCategoria {

    private final List<Categoria> categorias = new ArrayList<>();
    private Long proximoId = 1L;

    @Override
    public Categoria salvar(Categoria categoria) {
        categoria.setId(proximoId++);
        categorias.add(categoria);
        return categoria;
    }

    @Override
    public Optional<Categoria> buscarPorId(Long id) {
        return categorias.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    @Override
    public Optional<Categoria> buscarPorNome(String nome) {
        return categorias.stream()
                .filter(c -> c.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }

    @Override
    public List<Categoria> listarTodas() {
        return new ArrayList<>(categorias);
    }
}
