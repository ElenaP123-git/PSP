package MultiHilos.Semaforos.Ej4;

import java.util.ArrayList;
import java.util.List;

public class GestionaAccesoServidorWeb {
	public static void main(String[] args) {
		ServidorWeb servidor = new ServidorWeb(12);
		int numPeticiones = 20;

		List<Thread> hilos = new ArrayList<>();

		for (int i = 0; i < numPeticiones; i++) {
			hilos.add(new Thread(new PeticionWeb(servidor), "Peticion: " + (i + 1)));
		}

		for (Thread hilo : hilos) {
			hilo.start();
		}

		for (Thread hilo : hilos) {
			try {
				hilo.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		System.out.println("Todas las " + numPeticiones + " peticiones web han sido atendidas.");
	}
}
