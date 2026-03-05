package model;

public class Produto {
    private String id;
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = 0;
        this.id = "";

    }

    public String getNome() {
        return this.nome;
    }

    public String getId() {
        return this.id;
    }

    public double getPreco() {
        return this.preco;
    }

    public int getQuantidadeEmEstoque() {
        return this.quantidadeEmEstoque;
    }

    public double totalEmEstoque() {
        return this.preco * this.quantidadeEmEstoque;
    }

    public void setId(String id) {
        if(this.id.isBlank()) this.id = id;
    }

    public void addAoEstoque(int quantidade) {
        if (quantidade < 1) throw new IllegalArgumentException("Valor inserido e invalido");
        this.quantidadeEmEstoque += quantidade;
    }

    public void retirarDoEstoque(int quantidade) {
        if (quantidade > this.getQuantidadeEmEstoque())
            throw new IllegalArgumentException("Valor informado e maior que o estoque atual");
        this.quantidadeEmEstoque -= quantidade;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "id='" + id + '\'' +
                ", nome='" + nome + '\'' +
                ", preco=" + preco +
                ", quantidadeEmEstoque=" + quantidadeEmEstoque +
                '}';
    }
}
