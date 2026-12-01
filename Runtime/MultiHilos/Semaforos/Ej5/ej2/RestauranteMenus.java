package MultiHilos.Semaforos.Ej5.ej2;

import java.util.concurrent.Semaphore;

public class RestauranteMenus {

	private final Semaphore semaforoComida;
	private final Semaphore semaforoCliente;
	private final int comensalesPorMenu = 2;

	public RestauranteMenus() {
		this.semaforoComida = new Semaphore(0);
		this.semaforoCliente = new Semaphore(comensalesPorMenu);
	}

	public void prepararMenu(int numeroMenu) throws InterruptedException {
		System.out.println(Thread.currentThread().getName() + " empieza a preparar el menú " + numeroMenu + " (tarda 4 segundos)...");
		Thread.sleep(4000);
		System.out.println(Thread.currentThread().getName() + " ha terminado el menú " + numeroMenu + ". Disponible para " + comensalesPorMenu + " comensales.");
		semaforoComida.release(comensalesPorMenu);
	}

	public void comerMenu() {
		try {
			semaforoCliente.acquire();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return;
		}

		try {
			semaforoComida.acquire();
			System.out.println(Thread.currentThread().getName() + " está disfrutando del menú...");
			Thread.sleep(2000);
			System.out.println(Thread.currentThread().getName() + " ha terminado de comer su parte del menú.");
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} finally {
			semaforoCliente.release();
		}
	}
}