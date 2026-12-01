package MultiHilos.Semaforos.Ej1;

public class SemaforoBinario {
	private boolean estaLibre;
	
	public SemaforoBinario() {
		estaLibre = true;
	}
	
	public synchronized void adquirir() throws InterruptedException {
		while (!estaLibre) {
			wait();
		}
		estaLibre = false;
	}

	public synchronized void liberar() {
		estaLibre = true;
		notifyAll();
	}
}
