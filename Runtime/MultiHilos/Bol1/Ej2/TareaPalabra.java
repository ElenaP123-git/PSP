package MultiHilos.Bol1.Ej2;

public class TareaPalabra implements Runnable {
    private String palabra;

    public TareaPalabra(String palabra) {
        this.palabra = palabra;
    }

    @Override
    public void run() {
        while (true) {
            System.out.println(palabra);
            try {
                Thread.sleep(500); // Duerme 500 ms
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
