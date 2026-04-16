package src.Decoradores;
public class ImpuestoDecorador extends PedidoDecorador {
    private double impuesto;

    public ImpuestoDecorador(IDecoradorPedido pedido, double impuesto){
        super(pedido);
        this.impuesto=impuesto;
    }

    @Override
    public double getImporte(){
        double importeImpuesto = pedido.getImporte() * (1+(impuesto/100));
        return importeImpuesto;
    }

    @Override 
    public String toString(){
        String descripcion = "";
        double montoImpuesto = getImporte()-pedido.getImporte();
        descripcion=pedido.toString()+"\n"+
                    "Impuesto: -------------   "+String.format("%.2f", montoImpuesto)+" ("+
                    impuesto + " %)";
        return descripcion;
    }
    

    

}