package br.com.deposito;

import br.com.deposito.controlador.CategoriaControlador;
import br.com.deposito.controlador.MenuPrincipal;
import br.com.deposito.controlador.PedidoControlador;
import br.com.deposito.controlador.ProdutoControlador;
import br.com.deposito.repositorio.CategoriaRepositorioMemoria;
import br.com.deposito.repositorio.PedidoRepositorioMemoria;
import br.com.deposito.repositorio.ProdutoRepositorioMemoria;
import br.com.deposito.repositorio.RepositorioCategoria;
import br.com.deposito.repositorio.RepositorioPedido;
import br.com.deposito.repositorio.RepositorioProduto;
import br.com.deposito.servico.CategoriaServico;
import br.com.deposito.servico.PedidoServico;
import br.com.deposito.servico.ProdutoServico;
import br.com.deposito.util.Logger;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Logger logger = Logger.getInstancia();
        logger.info("Iniciando Sistema de Deposito de Bebidas...");

        // Repositorios (implementacoes em memoria)
        RepositorioCategoria categoriaRepositorio = new CategoriaRepositorioMemoria();
        RepositorioProduto produtoRepositorio = new ProdutoRepositorioMemoria();
        RepositorioPedido pedidoRepositorio = new PedidoRepositorioMemoria();

        // Servicos (dependem das interfaces de repositorio - Dependency Inversion)
        CategoriaServico categoriaServico = new CategoriaServico(categoriaRepositorio);
        ProdutoServico produtoServico = new ProdutoServico(produtoRepositorio, categoriaServico);
        PedidoServico pedidoServico = new PedidoServico(pedidoRepositorio, produtoServico);

        // Dados iniciais para teste
        cadastrarDadosIniciais(categoriaServico, produtoServico, logger);

        // Controladores
        Scanner scanner = new Scanner(System.in);
        CategoriaControlador categoriaControlador = new CategoriaControlador(categoriaServico, scanner);
        ProdutoControlador produtoControlador = new ProdutoControlador(produtoServico, scanner);
        PedidoControlador pedidoControlador = new PedidoControlador(pedidoServico, produtoServico, scanner);

        // Iniciar menu principal
        MenuPrincipal menu = new MenuPrincipal(categoriaControlador, produtoControlador, pedidoControlador, scanner);
        menu.iniciar();

        scanner.close();
    }

    private static void cadastrarDadosIniciais(CategoriaServico categoriaServico,
                                                ProdutoServico produtoServico,
                                                Logger logger) {
        logger.info("Cadastrando dados iniciais...");

        categoriaServico.cadastrar("Refrigerante", "Bebidas gaseificadas");
        categoriaServico.cadastrar("Cerveja", "Bebidas alcoolicas fermentadas");
        categoriaServico.cadastrar("Suco", "Bebidas naturais de frutas");

        produtoServico.cadastrar("Coca-Cola 2L", 1L, 8.99, 50);
        produtoServico.cadastrar("Guarana Antarctica 2L", 1L, 7.99, 40);
        produtoServico.cadastrar("Heineken 600ml", 2L, 12.50, 30);
        produtoServico.cadastrar("Brahma 350ml", 2L, 4.50, 100);
        produtoServico.cadastrar("Suco Del Valle 1L", 3L, 6.99, 40);

        logger.info("Dados iniciais cadastrados com sucesso!");
    }
}
