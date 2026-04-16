package src.Observadores;

import src.Decoradores.IDecoradorPedido;

public class NotificacionInterna implements IObservadorPedido {
    @Override
    public void actualizar(IDecoradorPedido pedido){
        
        System.out.println("Se ha confirmado: \n"+pedido+
                            "\nTotal: ----------------   "+String.format("%.2f", pedido.getImporte())+"\n\n");
    }   
}