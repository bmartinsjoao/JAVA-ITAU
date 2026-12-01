package br.com.pedidos;

import java.math.BigDecimal;
import java.util.List;

public final class TestePedidos {
    private static int testes;
    private static final PedidoFacade FACADE = new PedidoFacade();

    public static void main(String[] args) {
        Item item = new Item("Mouse", 2, new BigDecimal("50.00"));
        Pedido pedido = new Pedido("Cliente", List.of(item));
        var repo = RepositorioPedidos.getInstancia();
        conferir(repo == RepositorioPedidos.getInstancia(), "Singleton");
        conferir(FACADE.finalizar(pedido, new PagamentoPix()).totalFinal().equals(new BigDecimal("90.00")), "PIX");
        conferir(FACADE.finalizar(pedido, new PagamentoCartao()).totalFinal().equals(new BigDecimal("100.00")), "Cartão");
        conferir(FACADE.finalizar(pedido, new PagamentoBoleto()).totalFinal().equals(new BigDecimal("95.00")), "Boleto");
        conferir(repo.listar().size() == 3, "Registro dos pedidos");
        recusar(new Pedido(" ", List.of(item)), "Cliente inválido");
        recusar(new Pedido("Cliente", List.of()), "Pedido vazio");
        recusar(new Pedido("Cliente", List.of(new Item("Mouse", 0, BigDecimal.ONE))), "Quantidade inválida");
        recusar(new Pedido("Cliente", List.of(new Item("Mouse", 1, BigDecimal.ZERO))), "Preço inválido");
        recusar(new Pedido("Cliente", List.of(new Item("Mouse", 1, new BigDecimal("1.001")))), "Preço fracionário inválido");
        conferir(repo.listar().size() == 3, "Pedidos inválidos não são salvos");
        System.out.println(testes + " testes passaram.");
    }

    private static void recusar(Pedido pedido, String nome) {
        try {
            FACADE.finalizar(pedido, new PagamentoPix());
        } catch (IllegalArgumentException e) {
            testes++;
            return;
        }
        throw new AssertionError(nome);
    }

    private static void conferir(boolean ok, String nome) {
        if (!ok) throw new AssertionError(nome);
        testes++;
    }
}
