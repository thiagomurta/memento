package memento;

public class PedidoEstadoPago implements PedidoEstado{

    private PedidoEstadoPago(){};
    private static PedidoEstadoPago instance = new PedidoEstadoPago();
    public static PedidoEstadoPago getInstance(){ return instance; }

    @Override
    public String getNomeEstado() {
        return "Pago";
    }
}
