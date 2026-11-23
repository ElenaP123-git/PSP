package MultiHilos.Bol1.Ej8;

import java.util.Scanner;

public class GestionaInterrupcion {
    public static void main(String[] args) {
        Runnable tarea1 = new HiloPalabraInterrupible("SERVICIOS");
        Runnable tarea2 = new HiloPalabraInterrupible("PROCESOS");

        Thread hilo1 = new Thread(tarea1);
        Thread hilo2 = new Thread(tarea2);

        hilo1.start();
        hilo2.start();

        // El hilo principal se queda bloqueado esperando a que el usuario pulse ENTER
        System.out.println("Pulsa ENTER para detener los hilos...");
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine(); 

        // En cuanto el usuario pulsa ENTER, interrumpimos los hilos hijos
        System.out.println("\n Tecla ENTER pulsada. Interrumpiendo hilos...");
        hilo1.interrupt();
        hilo2.interrupt();
        
        scanner.close();
    }
}