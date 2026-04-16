package src.Decoradores;
public abstract class PedidoDecorador implements IDecoradorPedido{
    protected IDecoradorPedido pedido;

    public PedidoDecorador(IDecoradorPedido pedido){
        this.pedido = pedido;
    }
    @Override 
    public String getCodigo(){
        return pedido.getCodigo();
    }
}