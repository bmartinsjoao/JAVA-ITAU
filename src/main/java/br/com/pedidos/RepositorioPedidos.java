package br.com.pedidos;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// Singleton: uma instância do repositório em memória por classloader.
public final class RepositorioPedidos {
    private static final RepositorioPedidos INSTANCIA = new RepositorioPedidos();
    private final List<Recibo> recibos = new ArrayList<>();

    private RepositorioPedidos() { }

    public static RepositorioPedidos getInstancia() { return INSTANCIA; }

    public synchronized Recibo salvar(String cliente, String pagamento,
                                     BigDecimal original, BigDecimal total) {
        Recibo recibo = new Recibo(recibos.size() + 1L, cliente, pagamento, original, total);
        recibos.add(recibo);
        return recibo;
    }

    public synchronized List<Recibo> listar() { return List.copyOf(recibos); }
}
