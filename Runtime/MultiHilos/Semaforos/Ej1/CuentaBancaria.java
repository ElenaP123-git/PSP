package MultiHilos.Semaforos.Ej1;

import java.util.concurrent.Semaphore;

public class CuentaBancaria {
	private double saldo;
	
	public CuentaBancaria(double saldoInit) {
		this.saldo = saldoInit;
	}
	
	public void consultaDatos(String nombreHilo) {
		System.out.println(nombreHilo + " está consultando datos");
		try {
			Thread.sleep(3000);
		} catch(InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		System.out.println(nombreHilo + " ha terminado de consultar los datos");
	}
}
