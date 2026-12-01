package MultiHilos.Semaforos.Ej5;

import java.util.concurrent.Semaphore;

public class MesaCompartida {

	private final Semaphore semaforo;
	private final int numeroComensales;

	public MesaCompartida(int numeroComensales) {
		this.numeroComensales = numeroComensales;
		// Empieza con 0 permisos pq nadie puede comer hasta que el cocinero avise
		this.semaforo = new Semaphore(0);
	}

	public void servirPlato() {
		System.out.println(Thread.currentThread().getName() + " anuncia que hay un plato disponible");
		// Libera tantos permisos como comensales haya para que todos compartan el plato
		semaforo.release(numeroComensales);
	}

	public void esperarYComer() {
		System.out.println(Thread.currentThread().getName() + " espera pacientemente a que haya comida...");
		try {
			semaforo.acquire();
			System.out.println(Thread.currentThread().getName() + " comparte y come del plato disponible.");
			Thread.sleep(1000);
			System.out.println(Thread.currentThread().getName() + " ha terminado de comer.");
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
		}
	}
}