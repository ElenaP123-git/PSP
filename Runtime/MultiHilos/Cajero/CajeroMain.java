package MultiHilos.Cajero;

import java.util.ArrayList;
import java.util.List;

public class CajeroMain {

	//ATRIBUTOS
	private int saldoActual;
	
	//CONSTRUCTOR
	public CajeroMain(int saldoActual) {
		this.saldoActual = saldoActual;
	}

	//GETTERS Y SETTERS
	public int getSaldoActual() {
		return saldoActual;
	}

	public void setSaldoActual(int saldoActual) {
		this.saldoActual = saldoActual;
	}
	
	public static void main(String[] args) {
		CajeroMain cajero = new CajeroMain(1000);
		Cuenta cuenta = new Cuenta(cajero.getSaldoActual());
		
		int movimientos = 5;
		
		List<Thread> hilos = new ArrayList<>();
		
		hilos.add(new Thread(new IngresoHilo(cuenta, movimientos), "Ingreso-1"));
		hilos.add(new Thread(new IngresoHilo(cuenta, movimientos), "Ingreso-2"));
		
		hilos.add(new Thread(new RetiradaHilo(cuenta, movimientos), "Retirada-1"));
		hilos.add(new Thread(new RetiradaHilo(cuenta, movimientos), "Retirada-2"));
	
		for (Thread hilo : hilos) {
			hilo.start();
		}

		for (Thread hilo : hilos) {
			try {
				hilo.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		System.out.println("\nSaldo final en la cuenta: " + cuenta.getSaldo() + "€");
	}
	
	
}
