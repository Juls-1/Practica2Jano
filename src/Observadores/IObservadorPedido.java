package src.Observadores;

import src.Decoradores.IDecoradorPedido;

public interface IObservadorPedido {
    void actualizar(IDecoradorPedido pedido);
}
