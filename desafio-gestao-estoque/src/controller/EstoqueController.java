package controller;

import model.Movimentacao;
import model.Produto;
import service.EstoqueService;

import java.util.List;

public class EstoqueController {
    EstoqueService estoqueService;

    public EstoqueController() {
        this.estoqueService = new EstoqueService();
    }

    public String cadastrarProduto(String nome, double preco) {
        System.out.println("Produto criado!");
        return this.estoqueService.cadastrarProduto(nome, preco);
    }

    public void registrarEntrada(String produtoId, int quantidade) {
        System.out.println("Entrada registrada com sucesso!");
        this.estoqueService.registrarEntrada(produtoId, quantidade);
    }

    public void registrarSaida(String produtoId, int quantidade) {
        System.out.println("Saida registrada com sucesso!");
        this.estoqueService.registrarSaida(produtoId, quantidade);
    }

    public void deletarProduto(String produtoId) {
        System.out.println("Produto " + produtoId + " deletado!");
        this.estoqueService.deletarProduto(produtoId);
    }

    public List<Produto> listarProdutosComEstoqueBaixo(int limite) {
        return this.estoqueService.listarProdutosComEstoqueBaixo(limite);
    }

    public int consultarEstoque(String produtoId) {
        return this.estoqueService.consultarEstoque(produtoId);
    }

    public List<Produto> listarProdutos() {
        return this.estoqueService.listarProdutos();
    }

    public List<Movimentacao> listarMovimentacoesPorProduto(String produtoId) {
        return this.estoqueService.listarMovimentacoesPorProduto(produtoId);
    }

    public double calcularValorTotalEmEstoque() {
        return this.estoqueService.calcularValorTotalEmEstoque();
    }
}
