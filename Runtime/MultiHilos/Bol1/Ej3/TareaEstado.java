package MultiHilos.Bol1.Ej3;

public class TareaEstado implements Runnable {
    
    @Override
    public void run() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
