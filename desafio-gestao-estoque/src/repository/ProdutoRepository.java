package repository;

import model.Produto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProdutoRepository {
    private Map<String, Produto> estoque = new HashMap<>();

    private String gerarId() {
        String strs = "ABCDEFGHIJKLMNNOPQRSTUVXWYZabcdefghijklmnopqrstuvwxyz";
        char[] raw = strs.toCharArray();

        StringBuilder hash = new StringBuilder();

        for (int i = 0; i < 10; i++) {
            hash.append(raw[(int) (Math.random() * raw.length)]);
        }

        return hash.toString();
    }

    public Produto addProduto(Produto produto) {
        if (produto.getId().isBlank()) {
            produto.setId(this.gerarId());
        }

        String id = produto.getId();
        Produto find = this.estoque.get(id);

        if (find != null) throw new IllegalArgumentException("Produto ja cadastrado");

        this.estoque.put(id, produto);
        return produto;
    }

    public void removeProduto(String id) {
        if (id.isBlank()) throw new IllegalArgumentException("Id nao informado");
        Produto target = this.findById(id);

        if (target == null) throw new IllegalArgumentException("Produto nao encontrado");
        this.estoque.remove(id);
    }

    public void updateProduto(Produto produto) {
        String id = produto.getId();

        if (id.isBlank()) throw new IllegalArgumentException("Id nao informado");
        if (!this.estoque.containsKey(id)) throw new IllegalArgumentException("Produto nao encontrado");

        this.estoque.put(id, produto);
    }

    public Produto findById(String id) {
        return this.estoque.get(id);
    }

    public List<Produto> findByName(String name) {
        if(name.isBlank()) throw new IllegalArgumentException("Nome nao voi informado");
        return new ArrayList<>(this.estoque.values()).stream().filter(e -> e.getNome().equalsIgnoreCase(name)).toList();
    }

    public int consultarEstoque(String id) {
        if (id.isBlank()) throw new IllegalArgumentException("Id nao informado");
        Produto target = this.findById(id);
        if (target == null) throw new IllegalArgumentException("Produto nao encontrado");

        return target.getQuantidadeEmEstoque();
    }

    public List<Produto> listarProdutos() {
        return new ArrayList<>(this.estoque.values());
    }

    public List<Produto> listarProdutosComEstoqueBaixo(int limite){
        return this.estoque.values().stream().filter(e -> e.getQuantidadeEmEstoque() <= limite).toList();
    }
}
