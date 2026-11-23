package MultiHilos.Sinc;

public class Contador {
	
	//ATRIBUTOS
	private String texto;
    private int vocalesTotales = 0;

    //CONSTRUCTOR
    public Contador(String texto) {
        this.texto = texto;
    }

    //GETTERS Y SETTERS
    public String getTexto() {
        return texto;
    }

    public synchronized int getVocalesTotales() {
        return vocalesTotales;
    }
    
    //MÉTODOS
    
    public synchronized void sumarVocales(int cantidad) {
        vocalesTotales = vocalesTotales + cantidad;
    }

   
}
