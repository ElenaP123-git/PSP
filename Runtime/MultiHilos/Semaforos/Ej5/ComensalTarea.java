package MultiHilos.Semaforos.Ej5;

public class ComensalTarea implements Runnable {

	private final MesaCompartida mesa;

	public ComensalTarea(MesaCompartida mesa) {
		this.mesa = mesa;
	}

	@Override
	public void run() {
		mesa.esperarYComer();
	}
}