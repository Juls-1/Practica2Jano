package src.Decoradores;
public class EnvioDecorador extends PedidoDecorador {
    private double envio;

    public EnvioDecorador(IDecoradorPedido pedido, double envio){
        super(pedido);
        this.envio=envio;
    }

    @Override
    public double getImporte(){
        double importeEnvio = pedido.getImporte() + envio;
        return importeEnvio;
    }

    @Override
    public String toString(){
        String descripcion="";
        descripcion=pedido.toString()+"\n"+
                    "Gastos de Envío: ------   "+String.format("%.2f",envio);
        return descripcion;
    }
    
}
