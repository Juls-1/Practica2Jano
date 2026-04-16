package src;

import java.util.Scanner;

public class InputHandler{

    private Scanner sc= new Scanner(System.in);

    public String leerString(String mensaje){
        System.out.print(mensaje);
        return sc.nextLine();
    }

    public double leerDouble(String mensaje){
        while(true){
            try{
                System.out.print(mensaje);
                double valor = Double.parseDouble(sc.nextLine());
                if(valor < 0) throw new IllegalArgumentException();
                return valor;
            } catch(Exception ex){
                System.out.println("Valor Inválido, intenta nuevamente: ");
            }
        }
    }

    public int leerInt(String mensaje){
        while(true){
            try{
                System.out.print(mensaje);
                return Integer.parseInt(sc.nextLine());
            }catch (Exception ex){
                System.out.println("Opción Invalida.");
            }
        }
    }

}