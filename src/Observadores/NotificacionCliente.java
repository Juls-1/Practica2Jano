package src.Observadores;

import src.Decoradores.IDecoradorPedido;

public class NotificacionCliente implements IObservadorPedido {
    @Override
    public void actualizar(IDecoradorPedido pedido){
        System.out.println("Cliente notificado sobre Pedido "+pedido.getCodigo()+"\n");
    }   
}
