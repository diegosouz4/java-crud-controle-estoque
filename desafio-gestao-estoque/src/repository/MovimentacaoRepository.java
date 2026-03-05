package repository;

import model.Movimentacao;
import model.Produto;
import model.TipoMovimentacao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class MovimentacaoRepository {
    private Map<String, Movimentacao> movimentacoes = new HashMap<>();

    public Movimentacao addMovimentacao(Produto produto, int quantidade, TipoMovimentacao tipo, LocalDateTime dataHora) {
        Movimentacao novaMovimentacao = new Movimentacao(this.movimentacoes.size() + 1, produto.getId(), quantidade, tipo, dataHora);
        this.movimentacoes.put(String.valueOf(novaMovimentacao.id()), novaMovimentacao);
        return novaMovimentacao;
    }

    public List<Movimentacao> listarMovimentacoes(String produtoId) {
        return new ArrayList<>(this.movimentacoes.values()).stream().filter(m -> m.produtoId().equals(produtoId)).toList();
    }
}
