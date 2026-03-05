package model;

import java.time.LocalDateTime;

public record Movimentacao(int id, String produtoId, int quantidade, TipoMovimentacao tipo, LocalDateTime dataHora) {
}
