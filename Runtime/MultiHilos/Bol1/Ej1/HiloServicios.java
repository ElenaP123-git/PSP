package MultiHilos.Bol1.Ej1;

public class HiloServicios extends Thread {
    
    @Override
    public void run() {
        while (true) { // Bucle infinito
            System.out.println("SERVICIOS");
            try {
                Thread.sleep(500); // Se duerme 500 milisegundos
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}