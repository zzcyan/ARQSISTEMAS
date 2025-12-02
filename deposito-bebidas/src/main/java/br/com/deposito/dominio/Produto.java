package br.com.deposito.dominio;

public class Produto {

    private Long id;
    private String nome;
    private Categoria categoria;
    private double preco;
    private int estoque;

    public Produto(String nome, Categoria categoria, double preco, int estoque) {
        validarNome(nome);
        validarCategoria(categoria);
        validarPreco(preco);
        validarEstoque(estoque);
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.estoque = estoque;
    }

    private void validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do produto nao pode ser vazio");
        }
    }

    private void validarCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("Categoria do produto nao pode ser nula");
        }
    }

    private void validarPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("Preco nao pode ser negativo. Valor informado: " + preco);
        }
    }

    private void validarEstoque(int estoque) {
        if (estoque < 0) {
            throw new IllegalArgumentException("Estoque nao pode ser negativo. Valor informado: " + estoque);
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        validarCategoria(categoria);
        this.categoria = categoria;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        validarPreco(preco);
        this.preco = preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        validarEstoque(estoque);
        this.estoque = estoque;
    }

    @Override
    public String toString() {
        return String.format("%d - %s [%s] - R$ %.2f - Estoque: %d",
                id, nome, categoria.getNome(), preco, estoque);
    }
}
