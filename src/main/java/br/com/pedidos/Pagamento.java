package br.com.pedidos;

import java.math.BigDecimal;

// Strategy: cada implementação define uma regra de pagamento simulada.
public interface Pagamento {
    BigDecimal calcularValor(BigDecimal total);
    String nome();
}
