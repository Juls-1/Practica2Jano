package src;

import src.Observadores.NotificacionCliente;
import src.Observadores.NotificacionInterna;
import src.Observadores.Registro;

public class Menu {
    
    private InputHandler input;
    private Operaciones ops;

    public Menu(){
        input = new InputHandler();
        ops = new Operaciones();
    }

    public void iniciar() {

        System.out.println("========SISTEMA DE PEDIDOS========");

        String codigo = input.leerString("Introduzca código del pedido: ");
        double importe = input.leerDouble("Introduzca importe base: ");
        //System.out.println("DEBUG importe: " + importe);

        ops.crearPedido(codigo, importe);

        boolean salir = false;

        while(!salir && ops.pedidoActivo()){
            
            mostrarOpciones();
            int opcion = input.leerInt("Selecciona una opción: ");

            switch (opcion) {
                case 1:
                    ops.aplicarDescuento(
                        input.leerDouble("% Descuento (ej. 10): "));
                    break;
                
                case 2:
                    ops.aplicarImpuesto(
                        input.leerDouble("% Impuesto (ej. 18): "));
                    break;
                
                case 3:
                    ops.aplicarEnvio(
                        input.leerDouble("Coste de envío: "));
                    break;
                
                case 4:
                    ops.aplicarRecargo(
                        input.leerDouble("Recargo: "));
                    break;
                
                case 5:
                    System.out.println("\n---------- RESUMEN -----------");
                    System.out.println(ops.getResumen());
                    break;
                
                case 6:
                    confirmarPedido();
                    salir = true;
                    break;
                
                case 7: 
                    cancelarPedido();
                    salir = true;
                    break;

                default:
                    System.out.println("Opción Invalida");
            }
            
        }

    }

    private void mostrarOpciones(){
        System.out.println();
        System.out.println("------------MENU------------");
        System.out.println("1. Aplicar descuento");
        System.out.println("2. Añadir impuesto");
        System.out.println("3. Añadir envío");
        System.out.println("4. Añadir recargo");
        System.out.println("5. Ver Resumen");
        System.out.println("6. Confirmar pedido");
        System.out.println("7. Cancelar pedido");
        System.out.println();
    }

    private void confirmarPedido(){
        System.out.println("Confirmando Pedido........\n");

        Gestor gestor = new Gestor();
        gestor.agregarObservador(new NotificacionCliente());
        gestor.agregarObservador(new Registro());
        gestor.agregarObservador(new NotificacionInterna());

        gestor.confirmarPedido(ops.getPedido());
    }

    private void cancelarPedido() {
        ops.cancelarPedido();
        System.out.println("Pedido Cancelado.");
    }

}
