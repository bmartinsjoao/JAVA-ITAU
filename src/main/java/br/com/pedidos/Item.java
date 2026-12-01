package br.com.pedidos;

import java.math.BigDecimal;

public record Item(String nome, int quantidade, BigDecimal precoUnitario) {
    public BigDecimal subtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }
}
