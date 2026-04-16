package src;

import src.Decoradores.DescuentoDecorador;
import src.Decoradores.EnvioDecorador;
import src.Decoradores.IDecoradorPedido;
import src.Decoradores.ImpuestoDecorador;
import src.Decoradores.RecargoDecorador;
import src.Observadores.NotificacionCliente;
import src.Observadores.NotificacionInterna;
import src.Observadores.Registro;

public class MainPruebas {
    public static void main(String[] args) {

        IDecoradorPedido pedido1 = new PedidoBase("001",  20);
        //System.out.println(pedido1);
        //System.out.println();
        pedido1 = new DescuentoDecorador(pedido1, 30);
        //System.out.println(pedido1);
        pedido1 = new ImpuestoDecorador(pedido1, 18);
        //System.out.println(pedido1);
        pedido1 = new EnvioDecorador(pedido1, 5);
        //System.out.println(pedido1);
        pedido1 = new RecargoDecorador(pedido1, 2);
        //System.out.println(pedido1);
        //System.out.println("Total: ----------------   "+pedido1.getImporte());

        Gestor gestor = new Gestor();
        gestor.agregarObservador(new NotificacionCliente());
        gestor.agregarObservador(new NotificacionInterna());
        gestor.agregarObservador(new Registro());

        gestor.confirmarPedido(pedido1);
    }
}
