package service;

import model.Movimentacao;
import model.Produto;
import model.TipoMovimentacao;
import repository.MovimentacaoRepository;
import repository.ProdutoRepository;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public class EstoqueService {
    private ProdutoRepository estoque;
    private MovimentacaoRepository movimentacoes;

    public EstoqueService() {
        this.estoque = new ProdutoRepository();
        this.movimentacoes = new MovimentacaoRepository();
    }

    public String cadastrarProduto(String nome, double preco) {
        if (preco < 1.0) throw new IllegalArgumentException("Valor informado e invalido");
        if (nome.isBlank()) throw new IllegalArgumentException("Nome invalido");

        List<Produto> produtoByName = this.estoque.findByName(nome);
        if(!produtoByName.isEmpty()) throw new IllegalArgumentException("Produto ja cadastrado com esse nome");

        Produto produto = new Produto(nome, preco);
        this.estoque.addProduto(produto);

        System.out.println("produto criado com sucesso!");

        return produto.getId();
    }

    public void registrarEntrada(String produtoId, int quantidade) {
        if (produtoId.isBlank()) throw new IllegalArgumentException("Id informado e invalido");
        if (quantidade < 1) throw new IllegalArgumentException("Quantidade deve ser maior que 0");

        Produto produto = this.estoque.findById(produtoId);
        if (produto == null) throw new IllegalArgumentException("Produto invalido");

        produto.addAoEstoque(quantidade);
        this.estoque.updateProduto(produto);
        this.movimentacoes.addMovimentacao(produto, quantidade, TipoMovimentacao.ENTRADA, LocalDateTime.now());

        System.out.println("Entrada registrada com sucesso!");
    }

    public void registrarSaida(String produtoId, int quantidade) {
        if (produtoId.isBlank()) throw new IllegalArgumentException("Id informado e invalido");
        if (quantidade < 1) throw new IllegalArgumentException("Quantidade deve ser maior que 0");

        Produto produto = this.estoque.findById(produtoId);
        if (produto == null) throw new IllegalArgumentException("Produto invalido");

        if (produto.getQuantidadeEmEstoque() < quantidade)
            throw new IllegalArgumentException("Valor maior que o estoque atual");

        produto.retirarDoEstoque(quantidade);
        this.movimentacoes.addMovimentacao(produto, quantidade, TipoMovimentacao.SAIDA, LocalDateTime.now());
        System.out.println("Retirada registrada com sucesso!");
    }

    public void deletarProduto(String produtoId){
        if (produtoId.isBlank()) throw new IllegalArgumentException("Id informado e invalido");

        Produto produto = this.estoque.findById(produtoId);
        if (produto == null) throw new IllegalArgumentException("Produto invalido");

        List<Movimentacao> movimentacoes = this.listarMovimentacoesPorProduto(produtoId);
        if(!movimentacoes.isEmpty()) throw new IllegalArgumentException("Nao pode deletar produto com movimentacao");

        this.estoque.removeProduto(produtoId);
    }

    public List<Produto> listarProdutosComEstoqueBaixo(int limite){
        if(limite < 0) throw new IllegalArgumentException("O valor deve ser positivo");
        return this.estoque.listarProdutosComEstoqueBaixo(limite);
    }

    public int consultarEstoque(String produtoId){
        if (produtoId.isBlank()) throw new IllegalArgumentException("Id informado e invalido");
        return this.estoque.consultarEstoque(produtoId);
    }

    public List<Produto> listarProdutos() {
        return this.estoque.listarProdutos();
    }

    public List<Movimentacao> listarMovimentacoesPorProduto(String produtoId) {
        if (produtoId.isBlank()) throw new IllegalArgumentException("Id informado e invalido");
        return this.movimentacoes.listarMovimentacoes(produtoId);
    }

    public double calcularValorTotalEmEstoque(){
        return this.listarProdutos().stream().mapToDouble(Produto::totalEmEstoque).sum();
    }
}
