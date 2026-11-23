package MultiHilos.Bol1.Ej3;

import java.util.ArrayList;
import java.util.List;

public class PrincipalEjercicio3 {
    public static void main(String[] args) throws InterruptedException {
        List<Thread.State> listaEstados = new ArrayList<>();

        Runnable tarea = new TareaEstado();
        Thread hilo = new Thread(tarea);

        // Estado inicial: NEW
        listaEstados.add(hilo.getState());

        hilo.start();

        // Mapeamos los cambios de estado mientras esté vivo
        while (hilo.isAlive()) {
            Thread.State estadoActual = hilo.getState();
            Thread.State ultimoGuardado = listaEstados.get(listaEstados.size() - 1);
            
            if (ultimoGuardado != estadoActual) {
                listaEstados.add(estadoActual);
            }
        }

        hilo.join();

        // Estado final: TERMINATED
        listaEstados.add(hilo.getState());

        System.out.println("--- LISTA DE ESTADOS ---");
        for (Thread.State estado : listaEstados) {
            System.out.println("Estado: " + estado);
        }
    }
}