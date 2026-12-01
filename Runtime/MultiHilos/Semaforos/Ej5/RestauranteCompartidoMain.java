package MultiHilos.Semaforos.Ej5;

import java.util.ArrayList;
import java.util.List;

public class RestauranteCompartidoMain {

	public static void main(String[] args) {
		int numComensales = 3;
		MesaCompartida mesa = new MesaCompartida(numComensales);

		List<Thread> hilos = new ArrayList<>();
		hilos.add(new Thread(new CocineroTarea(mesa), "Cocinero"));
		hilos.add(new Thread(new ComensalTarea(mesa), "Comensal 1"));
		hilos.add(new Thread(new ComensalTarea(mesa), "Comensal 2"));
		hilos.add(new Thread(new ComensalTarea(mesa), "Comensal 3"));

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

		System.out.println("Todos han comido. Fin de la simulación.");
	}
}