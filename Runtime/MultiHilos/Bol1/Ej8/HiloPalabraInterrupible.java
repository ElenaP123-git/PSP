package MultiHilos.Bol1.Ej8;

public class HiloPalabraInterrupible implements Runnable {
    private String palabra;

    public HiloPalabraInterrupible(String palabra) {
        this.palabra = palabra;
    }

    @Override
    public void run() {
        // El hilo se ejecuta mientras NO haya recibido una orden de interrupción
        while (!Thread.currentThread().isInterrupted()) {
            System.out.println(palabra);
            try {
                Thread.sleep(500); // Duerme 500 ms
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); 
            }
        }
        System.out.println("Hilo " + palabra + " detenido correctamente.");
    }
}