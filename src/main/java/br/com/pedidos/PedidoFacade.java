package br.com.pedidos;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

// Facade: oferece uma operação única para o fluxo de finalização.
public final class PedidoFacade {
    private final ValidadorPedido validador = new ValidarCliente(
            new ValidarItens(new ValidarPrecos(null)));
    private final RepositorioPedidos repositorio = RepositorioPedidos.getInstancia();

    public Recibo finalizar(Pedido pedido, Pagamento pagamento) {
        Objects.requireNonNull(pedido, "Pedido obrigatório");
        Objects.requireNonNull(pagamento, "Pagamento obrigatório");
        validador.validar(pedido);
        BigDecimal original = pedido.total().setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = pagamento.calcularValor(original);
        return repositorio.salvar(pedido.cliente(), pagamento.nome(), original, total);
    }
}
