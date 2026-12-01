package MultiHilos.Semaforos.Ej4;

import java.util.concurrent.Semaphore;

public class ServidorWeb {
	private final Semaphore semaforo;

	public ServidorWeb(int maxPeticionesParalelo) {
		this.semaforo = new Semaphore(maxPeticionesParalelo);
	}

	public void realizaRequest() {
		try {
			semaforo.acquire();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return;
		}

		try {
			System.out.println(Thread.currentThread().getName() + " atendiendo petición (permisos disponibles: " + semaforo.availablePermits() + ")");
			Thread.sleep(2000);
			System.out.println(Thread.currentThread().getName() + " ha completado su petición.");
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} finally {
			System.out.println(Thread.currentThread().getName() + " libera el hueco en el servidor.");
			semaforo.release();
		}
	}
}
