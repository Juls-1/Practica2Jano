package src;
import java.util.ArrayList;
import java.util.List;

import src.Decoradores.IDecoradorPedido;
import src.Observadores.IObservadorPedido;

public class Gestor{
    private List<IObservadorPedido> observadores = new ArrayList<>();

    public void agregarObservador(IObservadorPedido obs){
        observadores.add(obs);
    }

    public void confirmarPedido(IDecoradorPedido pedido){
        for(int i = 0; i<observadores.size() ; i++){
            observadores.get(i).actualizar(pedido);
        }
    }
}