package MultiHilos.Cajero;

public class RetiradaHilo implements Runnable{

	//ATRIBUTOS
	private Cuenta cuenta;
	private int numMovimientos;
	
	//CONSTRUCTOR
	public RetiradaHilo(Cuenta cuenta, int numMovimientos) {
		this.cuenta = cuenta;
		this.numMovimientos = numMovimientos;
	}
	
	//MÉTODOS
	@Override
	public void run() {
		for (int i = 1; i <= numMovimientos; i++) {
			int aleatorio = (int) (Math.random() * 500 + 1);
			cuenta.retirarDinero(aleatorio);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				e.printStackTrace();
			}
		}
	}
}
