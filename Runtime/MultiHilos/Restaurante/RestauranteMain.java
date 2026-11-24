package MultiHilos.Restaurante;

import java.util.ArrayList;
import java.util.List;

public class RestauranteMain {
	public static void main(String[] args) {
		Bandeja bandeja = new Bandeja();
		
		List<Thread> hilos = new ArrayList<>();
		hilos.add(new Thread(new CocineroHilo(bandeja, "Cocinero")));
		hilos.add(new Thread(new ComensalHilo(bandeja, "Cliente 1")));
		hilos.add(new Thread(new ComensalHilo(bandeja, "Cliente 2")));
		hilos.add(new Thread(new ComensalHilo(bandeja, "Cliente 3")));
		
		for (Thread hilo: hilos) {
			hilo.start();
		}
		
		for(Thread hilo: hilos) {
			try {
				hilo.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println("El restaurante ha servido todos los platos.");
	}
}
