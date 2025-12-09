package memento;

public class PedidoEstadoNovo implements PedidoEstado{

    private PedidoEstadoNovo(){};
    private static PedidoEstadoNovo instance = new PedidoEstadoNovo();
    public static PedidoEstadoNovo getInstance(){ return instance; }

    @Override
    public String getNomeEstado() {
        return "Novo";
    }
}
