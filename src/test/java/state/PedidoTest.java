package state;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {
    @Test
    void deveIniciarNoEstadoRecebido() {
        Pedido pedido = new Pedido();
        assertEquals("Recebido", pedido.getNomeEstado());
    }

    @Test
    void deveMudarDeRecebidoParaPreparando() {
        Pedido pedido = new Pedido();
        pedido.preparar();
        assertEquals("Preparando", pedido.getNomeEstado());
    }

    @Test
    void deveMudarDePreparandoParaEntregue() {
        Pedido pedido = new Pedido();
        pedido.preparar();
        pedido.entregar();
        assertEquals("Entregue", pedido.getNomeEstado());
    }

    @Test
    void deveMudarDeRecebidoParaCancelado() {
        Pedido pedido = new Pedido();
        pedido.cancelar();
        assertEquals("Cancelado", pedido.getNomeEstado());
    }

    @Test
    void naoDeveCancelarPedidoEntregue() {
        Pedido pedido = new Pedido();
        pedido.preparar();
        pedido.entregar();
        assertEquals("Não é possível cancelar pedido entregue", pedido.cancelar());
        assertEquals("Entregue", pedido.getNomeEstado());
    }
}