package state;

public class PedidoStateEntregue implements PedidoState {
    public String getEstado() { return "Entregue"; }
    public String receber(Pedido pedido) { return "Pedido já foi entregue"; }
    public String preparar(Pedido pedido) { return "Pedido já foi entregue"; }
    public String entregar(Pedido pedido) { return "Pedido já foi entregue"; }
    public String cancelar(Pedido pedido) { return "Não é possível cancelar pedido entregue"; }
}