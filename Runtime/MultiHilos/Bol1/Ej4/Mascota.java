package MultiHilos.Bol1.Ej4;

public class Mascota implements Runnable {
    private String nombre;
    private int vecesComida;

    public Mascota(String nombre) {
        this.nombre = nombre;
        this.vecesComida = 0;
    }

    public void comer() {
        vecesComida++;
        System.out.println("La mascota " + nombre + " comienza a comer. (Vez " + vecesComida + ")");
        try {
            Thread.sleep(1000 * vecesComida);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("La mascota " + nombre + " ha terminado de comer.");
    }

    @Override
    public void run() {
        comer();
    }

    public int getVecesComida() {
        return vecesComida;
    }
}
