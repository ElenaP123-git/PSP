package MultiHilos.Bol1.Ej5y6;

import java.util.ArrayList;
import java.util.List;

import MultiHilos.Bol1.Ej4.Mascota;

public class GestionaMascotas {
    public static void main(String[] args) {
        
        // Tomamos el tiempo de inicio antes de arrancar los hilos
        long tiempo_comienzo = System.currentTimeMillis();

        Mascota lulu = new Mascota("Lulú");
        int numCuidadores = 100; // 100 cuidadores
        
        List<Thread> listaCuidadores = new ArrayList<>();

        for (int i = 0; i < numCuidadores; i++) {
            Thread cuidador = new Thread(lulu, "Cuidador " + (i + 1));
            listaCuidadores.add(cuidador);
            cuidador.start();
        }

        // El hilo principal espera a que TODOS terminen
        for (Thread hilo : listaCuidadores) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Tomamos el tiempo de fin una vez que todos los hilos han terminado (tras el join)
        long tiempo_fin = System.currentTimeMillis();
        
        // Calculamos la diferencia en milisegundos
        long tiempo_total = tiempo_fin - tiempo_comienzo;

        System.out.println("\n--- RESULTADO FINAL ---");
        System.out.println("Lulú ha comido un total de: " + lulu.getVecesComida() + " veces.");
        System.out.println("Tiempo total de ejecución: " + tiempo_total + " ms (" + (tiempo_total / 1000.0) + " segundos).");
    }
}