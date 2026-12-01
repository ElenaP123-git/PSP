package MultiHilos.Semaforos.Ej1;

public class CajeroHilos implements Runnable{
	
	private final SemaforoBinario semaforo;
	private final CuentaBancaria cuenta;
	private final String nombre;
	
	public CajeroHilos(SemaforoBinario semaforo, CuentaBancaria cuenta, String nombre) {
		super();
		this.semaforo = semaforo;
		this.cuenta = cuenta;
		this.nombre = nombre;
	}

	@Override
	public void run() {
		try {
			semaforo.adquirir(); 
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return; 
		}

		try {
			System.out.println(nombre + " ha adquirido el semáforo.");
			cuenta.consultaDatos(nombre);
		} finally {
			System.out.println(nombre + " libera el semáforo.");
			semaforo.liberar();
		}
		
	}
	
	
}
