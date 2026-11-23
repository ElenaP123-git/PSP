package MultiHilos.Sinc;

public class HiloContador implements Runnable{
	
	//ATRIBUTOS
	private Contador recurso;
	private char vocal;
	
	//CONSTRUCTOR
	public HiloContador(Contador recurso, char vocal) {
		super();
		this.recurso = recurso;
		this.vocal = vocal;
	}
	
	@Override
	public void run() {
		String texto = recurso.getTexto();
		int contador = 0;
		
		for(int i = 0; i < texto.length(); i++) {
			char letra = texto.charAt(i); //letra en pos i
			if(letra == vocal) { //char no tiene equals
				contador++;
			}
		}
		System.out.println(Thread.currentThread().getName() + " ha contado: " + contador + " vocales");
		recurso.sumarVocales(contador);
	}

	

}
