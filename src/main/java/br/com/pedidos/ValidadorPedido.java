package br.com.pedidos;

// Chain of Responsibility: cada etapa valida e encaminha à próxima.
public abstract class ValidadorPedido {
    private final ValidadorPedido proximo;

    protected ValidadorPedido(ValidadorPedido proximo) {
        this.proximo = proximo;
    }

    public final void validar(Pedido pedido) {
        verificar(pedido);
        if (proximo != null) proximo.validar(pedido);
    }

    protected abstract void verificar(Pedido pedido);
}
