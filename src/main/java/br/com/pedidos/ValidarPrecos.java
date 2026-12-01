package br.com.pedidos;

public final class ValidarPrecos extends ValidadorPedido {
    public ValidarPrecos(ValidadorPedido proximo) { super(proximo); }

    protected void verificar(Pedido pedido) {
        for (Item item : pedido.itens()) {
            if (item.precoUnitario() == null || item.precoUnitario().signum() <= 0
                    || item.precoUnitario().stripTrailingZeros().scale() > 2) {
                throw new IllegalArgumentException("O preço deve ser positivo e ter até duas casas decimais.");
            }
        }
    }
}
