package memento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    @Test
    void deveArmazenarEstadosPedido(){
        Pedido pedido = new Pedido();
        pedido.setEstado(PedidoEstadoNovo.getInstance());
        pedido.setEstado(PedidoEstadoPago.getInstance());
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
        assertEquals(3, pedido.getMemento().size());
    }

    @Test
    void deveRetornarEstadoInicial(){
        Pedido pedido = new Pedido();
        pedido.setEstado(PedidoEstadoNovo.getInstance());
        pedido.setEstado(PedidoEstadoPago.getInstance());
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
        pedido.restaurarEstado(0);
        assertEquals(PedidoEstadoNovo.getInstance(), pedido.getEstado());
    }

    @Test
    void deveRetornarTerceiroEstado(){
        Pedido pedido = new Pedido();
        pedido.setEstado(PedidoEstadoNovo.getInstance());
        pedido.setEstado(PedidoEstadoPago.getInstance());
        pedido.setEstado(PedidoEstadoEnviado.getInstance());
        pedido.setEstado(PedidoEstadoCancelado.getInstance());
        pedido.restaurarEstado(2);
        assertEquals(PedidoEstadoEnviado.getInstance(), pedido.getEstado());
    }

    @Test
    void deveRetornarIndiceInvalido(){
        try{
            Pedido pedido = new Pedido();
            pedido.setEstado(PedidoEstadoNovo.getInstance());

            pedido.restaurarEstado(1);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Índice inválido.", e.getMessage());
        }
    }

}