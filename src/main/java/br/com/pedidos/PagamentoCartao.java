package br.com.pedidos;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class PagamentoCartao implements Pagamento {
    public BigDecimal calcularValor(BigDecimal total) {
        return total.setScale(2, RoundingMode.HALF_UP);
    }
    public String nome() { return "Cartão"; }
}
