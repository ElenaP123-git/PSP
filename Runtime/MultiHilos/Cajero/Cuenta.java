package MultiHilos.Cajero;

public class Cuenta {
	
	//ATRIBUTOS
	private int saldo;

	//CONSTRUCTOR
	public Cuenta(int saldo) {
		super();
		this.saldo = saldo;
	}

	//GETTERS Y SETTERS
	public int getSaldo() {
		return saldo;
	}

	public void setSaldo(int saldo) {
		this.saldo = saldo;
	}
	
	//MÉTODOS
	public synchronized void ingresarDinero(int cantidad) {
		saldo = saldo + cantidad;
		System.out.println(Thread.currentThread().getName() + " ingresa " + cantidad + "€");
	}
	
	public synchronized void retirarDinero(int cantidad) {
		if(saldo < cantidad) {
			System.out.println(Thread.currentThread().getName() + " intentó retirar dinero pero no hay suficiente saldo");
		} else {
			saldo = saldo - cantidad;
			System.out.println(Thread.currentThread().getName() + " retiró " + cantidad + "€");
		}
	}
}
