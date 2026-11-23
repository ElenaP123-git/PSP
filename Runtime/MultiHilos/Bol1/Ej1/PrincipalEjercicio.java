package MultiHilos.Bol1.Ej1;

public class PrincipalEjercicio {
    
    public static void main(String[] args) {
        // Creamos los dos hilos
        HiloServicios h1 = new HiloServicios();
        HiloProcesos h2 = new HiloProcesos();
        
        // Los ponemos en marcha en paralelo
        h1.start();
        h2.start();
    }
}