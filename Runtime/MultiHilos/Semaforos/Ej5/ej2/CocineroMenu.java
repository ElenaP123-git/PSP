package MultiHilos.Semaforos.Ej5.ej2;

public class CocineroMenu implements Runnable {

	private final RestauranteMenus restaurante;
	private final int totalMenus;

	public CocineroMenu(RestauranteMenus restaurante, int totalMenus) {
		this.restaurante = restaurante;
		this.totalMenus = totalMenus;
	}

	@Override
	public void run() {
		for (int i = 1; i <= totalMenus; i++) {
			try {
				restaurante.prepararMenu(i);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				e.printStackTrace();
			}
		}
		System.out.println(Thread.currentThread().getName() + " ha terminado de preparar todos los menús.");
	}
}