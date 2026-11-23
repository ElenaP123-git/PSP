package MultiHilos.Bol1.Ej2;

public class PrincipalEjercicio2 {
    public static void main(String[] args) {
        Runnable tarea1 = new TareaPalabra("SERVICIOS");
        Runnable tarea2 = new TareaPalabra("PROCESOS");

        // Thread para poder llamar a start()
        Thread hilo1 = new Thread(tarea1);
        Thread hilo2 = new Thread(tarea2);

        hilo1.start();
        hilo2.start();
    }
}