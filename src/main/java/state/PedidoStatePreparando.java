package state;

public class PedidoStatePreparando implements PedidoState {
    public String getEstado() { return "Preparando"; }
    public String receber(Pedido pedido) { return "Pedido já foi recebido"; }
    public String preparar(Pedido pedido) { return "Pedido já está em preparação"; }
    public String entregar(Pedido pedido) {
        pedido.setEstado(new PedidoStateEntregue());
        return "Pedido entregue";
    }
    public String cancelar(Pedido pedido) {
        pedido.setEstado(new PedidoStateCancelado());
        return "Pedido cancelado";
    }
}