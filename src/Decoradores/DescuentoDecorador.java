package src.Decoradores;
public class DescuentoDecorador extends PedidoDecorador{
    private double descuento;

    public DescuentoDecorador(IDecoradorPedido pedido, double porcentaje){
        super(pedido);
        this.descuento=porcentaje;
    }

    @Override
    public double getImporte(){
        double importeDescuento = pedido.getImporte()*(1-(descuento/100));
        return importeDescuento;
    }

    @Override
    public String toString(){
        String descripcion = "";
        double montoDescuento = pedido.getImporte()-getImporte();
        descripcion = pedido.toString()+"\n"+
                      "Descuento: ------------  "+ String.format("%.2f", -montoDescuento) +" (" 
                      + descuento + " %)";
        return descripcion;

    }


}