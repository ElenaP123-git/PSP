package MultiHilos.Semaforos.Ej5.ej2;

import java.util.ArrayList;
import java.util.List;

public class GestionaRestauranteMenus {

	public static void main(String[] args) {
		RestauranteMenus restaurante = new RestauranteMenus();

		int numComensales = 6;
		int menusNecesarios = 3; // 3 menús x 2 comensales = 6 comensales

		List<Thread> hilos = new ArrayList<>();
		hilos.add(new Thread(new CocineroMenu(restaurante, menusNecesarios), "Cocinero"));

		for (int i = 1; i <= numComensales; i++) {
			hilos.add(new Thread(new ComensalMenu(restaurante), "Comensal " + i));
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

		System.out.println("Servicio finalizado.");
	}
}