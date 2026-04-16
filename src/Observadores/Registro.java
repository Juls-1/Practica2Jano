package src.Observadores;

import java.io.FileWriter;
import java.io.IOException;

import src.Decoradores.IDecoradorPedido;

public class Registro implements IObservadorPedido{

    @Override
    public void actualizar(IDecoradorPedido pedido){
        try (FileWriter fw = new FileWriter("pedidos.txt",true)) {
            fw.write(pedido.toString() + "\n"+
            "Total: ----------------   "+String.format("%.2f", pedido.getImporte())+"\n\n");
        }catch (IOException ex){
            ex.getMessage();
        }
    }
 }