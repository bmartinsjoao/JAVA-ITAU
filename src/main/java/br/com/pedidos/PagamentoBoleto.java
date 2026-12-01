package br.com.pedidos;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class PagamentoBoleto implements Pagamento {
    public BigDecimal calcularValor(BigDecimal total) {
        return total.multiply(new BigDecimal("0.95")).setScale(2, RoundingMode.HALF_UP);
    }
    public String nome() { return "Boleto"; }
}
