package MultiHilos.Bol1.Ej4;


public class GestionaMascotas {
    public static void main(String[] args) throws InterruptedException {
        Mascota lulu = new Mascota("Lulú");

        // Creamos 5 hilos asociados a la misma instancia de Lulú
        Thread c1 = new Thread(lulu, "Cuidador 1");
        Thread c2 = new Thread(lulu, "Cuidador 2");
        Thread c3 = new Thread(lulu, "Cuidador 3");
        Thread c4 = new Thread(lulu, "Cuidador 4");
        Thread c5 = new Thread(lulu, "Cuidador 5");

        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c5.start();

        c1.join();
        c2.join();
        c3.join();
        c4.join();
        c5.join();

        System.out.println("Lulú ha comido un total de: " + lulu.getVecesComida() + " veces.");
    }
}
