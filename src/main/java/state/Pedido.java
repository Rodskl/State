package state;

public class Pedido {
    private PedidoState estado;

    public Pedido() {
        this.estado = new PedidoStateRecebido();
    }

    public void setEstado(PedidoState estado) {
        this.estado = estado;
    }

    public String receber() { return estado.receber(this); }
    public String preparar() { return estado.preparar(this); }
    public String entregar() { return estado.entregar(this); }
    public String cancelar() { return estado.cancelar(this); }

    public String getNomeEstado() {
        return estado.getEstado();
    }
}