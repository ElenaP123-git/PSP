package MultiHilos.Cajero;

public class IngresoHilo implements Runnable{

	//ATRIBUTOS
	private Cuenta cuenta;
	private int numMovimientos;
	
	//CONSTRUCTOR
	public IngresoHilo(Cuenta cuenta, int numMovimientos) {
		super();
		this.cuenta = cuenta;
		this.numMovimientos = numMovimientos;
	}
	
	//MÉTODOS
	@Override
	public void run() {
		for(int i = 1; i <= numMovimientos; i++){
			int aleatorio = (int) (Math.random() * 500 + 1);
			cuenta.ingresarDinero(aleatorio);
			try {
				Thread.sleep(500);
			} catch(InterruptedException e) {
				Thread.currentThread().interrupt();
				e.printStackTrace();
			}
		}
	}
}
