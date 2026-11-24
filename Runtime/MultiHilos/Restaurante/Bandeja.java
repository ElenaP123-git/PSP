package MultiHilos.Restaurante;

import java.util.ArrayList;
import java.util.List;

public class Bandeja {

	// ATRIBUTOS
	private final int capacidad;
	List<String> bandejaPlatos;

	// CONSTRUCTOR
	public Bandeja() {
		this.bandejaPlatos = new ArrayList<>();
		this.capacidad = 3;
	}

	// MÉTODOS
	public synchronized void pongoPlato(String plato) throws InterruptedException {
		while (bandejaPlatos.size() == capacidad) {
			System.out.println(Thread.currentThread().getName() + " espera: bandeja llena (" + bandejaPlatos.size() + "/" + capacidad + ")");
			wait();
		}
		bandejaPlatos.add(plato);
		System.out.println(Thread.currentThread().getName() + " deposita " + plato + " (" + bandejaPlatos.size() + "/" + capacidad + ")");
		notifyAll();
	}

	public synchronized String retiroPlato() throws InterruptedException {
		while (bandejaPlatos.isEmpty()) {
			System.out.println(Thread.currentThread().getName() + " espera: la bandeja está vacía");
			wait();
		}
		String plato = bandejaPlatos.remove(0);
		System.out.println(Thread.currentThread().getName() + " retira " + plato + " (" + bandejaPlatos.size() + "/" + capacidad + ")");
		notifyAll();
		return plato;
	}
}