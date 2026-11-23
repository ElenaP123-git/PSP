package MultiHilos.Sinc;

import java.util.ArrayList;
import java.util.List;

public class GestionaHilo {
	public static void main(String[] args) throws InterruptedException {
		Contador recurso = new Contador("Progamación de servicios y procesos");
		
		List<Thread> hilos = new ArrayList<>();
		
		hilos.add(new Thread(new HiloContador(recurso, 'a'), "Hilo A")); //cada hilo busca una letra
        hilos.add(new Thread(new HiloContador(recurso, 'e'), "Hilo E"));
        hilos.add(new Thread(new HiloContador(recurso, 'i'), "Hilo I"));
        hilos.add(new Thread(new HiloContador(recurso, 'o'), "Hilo O"));
        hilos.add(new Thread(new HiloContador(recurso, 'u'), "Hilo U"));
        
        for (Thread hilo: hilos) {
        	hilo.start();
        }
        

        for (Thread hilo: hilos) {
        	hilo.join();
        }
        
        System.out.println("Vocales totales: " + recurso.getVocalesTotales());
	}

}
