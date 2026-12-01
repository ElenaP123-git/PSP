package MultiHilos.Semaforos.Ej5;

public class CocineroTarea implements Runnable {

	private final MesaCompartida mesa;

	public CocineroTarea(MesaCompartida mesa) {
		this.mesa = mesa;
	}

	@Override
	public void run() {
		try {
			System.out.println(Thread.currentThread().getName() + " empieza a preparar el plato (tarda 3 segundos)...");
			Thread.sleep(3000);
			mesa.servirPlato();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
		}
	}
}