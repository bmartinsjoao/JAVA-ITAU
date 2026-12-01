package br.com.pedidos;

import java.math.BigDecimal;
import java.util.List;

public final class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("Maria", List.of(
                new Item("Teclado", 1, new BigDecimal("120.00")),
                new Item("Mouse", 2, new BigDecimal("40.00"))));
        PedidoFacade facade = new PedidoFacade();
        System.out.println("=== Sistema de pedidos (simulação) ===");
        for (Pagamento pagamento : List.of(new PagamentoPix(), new PagamentoCartao(), new PagamentoBoleto())) {
            Recibo recibo = facade.finalizar(pedido, pagamento);
            System.out.printf("Pedido %d | %s | %s | Original: R$ %s | Final: R$ %s%n",
                    recibo.numero(), recibo.cliente(), recibo.pagamento(),
                    moeda(recibo.totalOriginal()), moeda(recibo.totalFinal()));
        }
        try {
            facade.finalizar(new Pedido("Maria", List.of()), new PagamentoPix());
        } catch (IllegalArgumentException e) {
            System.out.println("Pedido recusado: " + e.getMessage());
        }
    }

    private static String moeda(BigDecimal valor) {
        return valor.toPlainString().replace('.', ',');
    }
}
