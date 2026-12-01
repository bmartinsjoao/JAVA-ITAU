package br.com.pedidos;

public final class ValidarItens extends ValidadorPedido {
    public ValidarItens(ValidadorPedido proximo) { super(proximo); }

    protected void verificar(Pedido pedido) {
        if (pedido.itens().isEmpty()) {
            throw new IllegalArgumentException("O pedido precisa de pelo menos um item.");
        }
        for (Item item : pedido.itens()) {
            if (item.nome() == null || item.nome().isBlank()) {
                throw new IllegalArgumentException("Informe o nome do item.");
            }
            if (item.quantidade() <= 0) {
                throw new IllegalArgumentException("A quantidade deve ser positiva.");
            }
        }
    }
}
