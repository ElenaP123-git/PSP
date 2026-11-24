package MultiHilos.Restaurante;

public class ComensalHilo implements Runnable{
	
	//ATRIBUTOS
	private Bandeja bandeja;
	private String nombre;
	private int platosAComer;
	
	//CONSTRUCTOR
	public ComensalHilo(Bandeja bandeja, String nombre) {
		super();
		this.bandeja = bandeja;
		this.nombre = nombre;
		this.platosAComer = 4;
	}
	
	//MÉTODOS
	@Override
	public void run() {
		Thread.currentThread().setName(nombre);
		System.out.println(nombre + " entra al restaurante");
		
		for(int i = 1; i <= platosAComer; i++) {
			try {
				String plato = bandeja.retiroPlato();
				System.out.println(nombre + " está comiendo " + plato);
				Thread.sleep(3000);
				System.out.println(nombre + " ha terminado de comer" + plato + " plato");
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				e.printStackTrace();
			}
		}
		System.out.println(nombre + " ha terminado de comer sus " + platosAComer + " platos");
	}
	
}
