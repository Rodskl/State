package state;

public class PedidoStateRecebido implements PedidoState {
    public String getEstado() { return "Recebido"; }
    public String receber(Pedido pedido) { return "Pedido já foi recebido"; }
    public String preparar(Pedido pedido) {
        pedido.setEstado(new PedidoStatePreparando());
        return "Pedido em preparação";
    }
    public String entregar(Pedido pedido) { return "Não é possível entregar um pedido recebido"; }
    public String cancelar(Pedido pedido) {
        pedido.setEstado(new PedidoStateCancelado());
        return "Pedido cancelado";
    }
}