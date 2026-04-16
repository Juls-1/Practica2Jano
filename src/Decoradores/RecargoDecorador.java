package src.Decoradores;
public class RecargoDecorador extends PedidoDecorador {
    double recargo;

    public RecargoDecorador(IDecoradorPedido pedido, double recargo){
        super(pedido);
        this.recargo = recargo;
    }

    @Override
    public double getImporte(){
        double importeRecargo = pedido.getImporte() + recargo;
        return importeRecargo;
    }

    @Override
    public String toString(){
        String descripcion="";
        descripcion=pedido.toString()+" \n"+
                    "Recargo: --------------   "+ String.format("%.2f", recargo);
        return descripcion;
    }
    
}
