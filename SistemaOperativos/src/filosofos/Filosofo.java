package filosofos;

import java.util.Random;

public class Filosofo extends Thread {
    private int id;
    private Mesa mesa;
    private Random random = new Random();
    private static final int TIEMPO_MAX = 2000;
    private boolean ejecutando = true;
    
    public Filosofo(int id, Mesa mesa) {
        this.id = id;
        this.mesa = mesa;
    }
    
    @Override
    public void run() {
        try {
            while (ejecutando) {
                think();
                mesa.takeForks(id);
                eat();
                mesa.putForks(id);
            }
        } catch (InterruptedException e) {
            System.out.println("Filósofo " + id + " interrumpido");
        }
    }
    
    // Estas funciones son para TIEMPOS VARIABLES para el analisis de interbloqueo
    private void think() throws InterruptedException {
        System.out.println("Filósofo " + id + " está pensando.");
        Thread.sleep(random.nextInt(TIEMPO_MAX));
    }
    
    private void eat() throws InterruptedException {
        System.out.println("Filósofo " + id + " está comiendo.");
        Thread.sleep(random.nextInt(TIEMPO_MAX));
    }
    /*
 	// Estas funciones son para TIEMPOS FIJOS para el analisis de interbloqueo
    private void think() throws InterruptedException {
        Thread.sleep(1000); // 1 segundo fijo
    }
    private void eat() throws InterruptedException {
        Thread.sleep(1000); // 1 segundo fijo
    }
    */
    
    public void detener() {
        this.ejecutando = false;
        this.interrupt();
    }
}