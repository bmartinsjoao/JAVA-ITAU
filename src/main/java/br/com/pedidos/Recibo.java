package br.com.pedidos;

import java.math.BigDecimal;

public record Recibo(long numero, String cliente, String pagamento,
                     BigDecimal totalOriginal, BigDecimal totalFinal) { }
