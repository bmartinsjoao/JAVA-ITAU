package br.com.pedidos;

public final class ValidarCliente extends ValidadorPedido {
    public ValidarCliente(ValidadorPedido proximo) { super(proximo); }

    protected void verificar(Pedido pedido) {
        if (pedido.cliente() == null || pedido.cliente().isBlank()) {
            throw new IllegalArgumentException("Informe o nome do cliente.");
        }
    }
}
