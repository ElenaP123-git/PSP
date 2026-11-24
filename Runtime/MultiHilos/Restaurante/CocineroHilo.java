package MultiHilos.Restaurante;

public class CocineroHilo implements Runnable{
	
	//ATRIBUTOS
	private Bandeja bandeja;
	private String nombreHilo;
	private int totalPlatos;
	
	//CONSTRUCTOR
	public CocineroHilo(Bandeja bandeja, String nombreHilo) {
		super();
		this.bandeja = bandeja;
		this.nombreHilo = nombreHilo;
		this.totalPlatos = 12;
	}
	
	//MÉTODOS
	@Override
	public void run() {
		Thread.currentThread().setName(this.nombreHilo);
		System.out.println("Empieza hilo " + Thread.currentThread().getName());
		
		for (int i = 0; i < totalPlatos; i++) {
			try {
				System.out.println(nombreHilo + " empieza a preparar el plato " + i);
				Thread.sleep(5000);
				System.out.println("Se pone a cocinar " + this.nombreHilo);
				bandeja.pongoPlato(nombreHilo);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				e.printStackTrace();
			}
		}
		System.out.println(nombreHilo + " ha preparado ya sus " + totalPlatos + " platos.");
		
	}
}
