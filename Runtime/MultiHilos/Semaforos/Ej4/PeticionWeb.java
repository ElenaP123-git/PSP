package MultiHilos.Semaforos.Ej4;

public class PeticionWeb implements Runnable{
	private final ServidorWeb servidor;

	public PeticionWeb(ServidorWeb servidor) {
		this.servidor = servidor;
	}

	@Override
	public void run() {
		servidor.realizaRequest();
	}
}
