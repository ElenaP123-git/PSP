package MultiHilos.Semaforos.Ej1;

import MultiHilos.Cajero.Cuenta;

public class CajeroMain {
	public static void main(String[] args) {
		SemaforoBinario semaforo = new SemaforoBinario();
		CuentaBancaria cuenta = new CuentaBancaria(1500.0);

		Thread cajero1 = new Thread(new CajeroHilos(semaforo, cuenta, "Cajero 1"));
		Thread cajero2 = new Thread(new CajeroHilos(semaforo, cuenta, "Cajero 2"));

		cajero1.start();
		cajero2.start();
	}
}
