package src;

import src.Decoradores.IDecoradorPedido;

public class PedidoBase implements IDecoradorPedido{
    String codigo;
    double importeBase;

    PedidoBase(String codigo, double importeBase){
        this.codigo=codigo;
        this.importeBase=importeBase;
    }

    @Override
    public String getCodigo(){return this.codigo;}

    @Override
    public double getImporte(){
        return this.importeBase;
    }
    @Override
    public String toString(){
        String descripcion="";
        descripcion ="Pedido: ---------------   "+ codigo + "\n"+
              "Importe Base: ---------   "+ String.format("%.2f", importeBase);
        return descripcion;
    }
}