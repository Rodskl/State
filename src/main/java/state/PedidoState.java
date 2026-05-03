package state;

public interface PedidoState {
    String getEstado();
    String receber(Pedido pedido);
    String preparar(Pedido pedido);
    String entregar(Pedido pedido);
    String cancelar(Pedido pedido);
}