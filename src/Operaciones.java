package src;

import src.Decoradores.DescuentoDecorador;
import src.Decoradores.EnvioDecorador;
import src.Decoradores.IDecoradorPedido;
import src.Decoradores.ImpuestoDecorador;
import src.Decoradores.RecargoDecorador;

public class Operaciones {
    
    private IDecoradorPedido pedido;

    public void crearPedido(String id, double importeBase){
        pedido = new PedidoBase(id, importeBase);
    }

    public void aplicarDescuento(double porcentaje){
        pedido = new DescuentoDecorador(pedido, porcentaje);
    }

    public void aplicarImpuesto(double impuesto){
        pedido = new ImpuestoDecorador(pedido, impuesto);
    }

    public void aplicarEnvio(double envio){
        pedido = new EnvioDecorador(pedido, envio);
    }

    public void aplicarRecargo(double recargo){
        pedido = new RecargoDecorador(pedido, recargo);
    }

    public String getResumen(){
        return pedido.toString() + 
        "\nTotal: ----------------   "+ String.format("%.2f", pedido.getImporte())+"\n";
    }
    
    public IDecoradorPedido getPedido(){
        return pedido;
    }

    public void cancelarPedido(){
        pedido=null;
    }

    public boolean pedidoActivo(){
        return pedido != null;
    }
}
