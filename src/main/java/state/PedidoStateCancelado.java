package state;

public class PedidoStateCancelado implements PedidoState {
    public String getEstado() { return "Cancelado"; }
    public String receber(Pedido pedido) { return "Pedido cancelado"; }
    public String preparar(Pedido pedido) { return "Pedido cancelado"; }
    public String entregar(Pedido pedido) { return "Pedido cancelado"; }
    public String cancelar(Pedido pedido) { return "Pedido já está cancelado"; }
}