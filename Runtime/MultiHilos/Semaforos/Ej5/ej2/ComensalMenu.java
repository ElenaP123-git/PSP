package MultiHilos.Semaforos.Ej5.ej2;

public class ComensalMenu implements Runnable {

	private final RestauranteMenus restaurante;

	public ComensalMenu(RestauranteMenus restaurante) {
		this.restaurante = restaurante;
	}

	@Override
	public void run() {
		restaurante.comerMenu();
	}
}