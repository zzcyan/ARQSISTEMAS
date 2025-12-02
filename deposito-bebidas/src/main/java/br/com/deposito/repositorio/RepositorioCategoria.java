package br.com.deposito.repositorio;

import br.com.deposito.dominio.Categoria;
import java.util.List;
import java.util.Optional;

// Interface para acesso a dados de Categoria (Dependency Inversion - SOLID)
public interface RepositorioCategoria {

    Categoria salvar(Categoria categoria);

    Optional<Categoria> buscarPorId(Long id);

    Optional<Categoria> buscarPorNome(String nome);

    List<Categoria> listarTodas();
}
