package filosofos;

import java.util.concurrent.Semaphore;

public class Mesa {
    private static final int N = 5;
    private static final int THINKING = 0;
    private static final int HUNGRY = 1;
    private static final int EATING = 2;
    
    private int[] estados = new int[N];			// Estado para cada Filosofo
    private Semaphore mutex = new Semaphore(1);	// Proteccion de la seccion critica
    private Semaphore[] s = new Semaphore[N];	// Semaforo para cada Filosofo
    private int[] vecesComido = new int[N];
    
    public Mesa() {
        for (int i = 0; i < N; i++) {
            s[i] = new Semaphore(0);
            estados[i] = THINKING;
            vecesComido[i] = 0;
        }
    }
    
    public void takeForks(int i) throws InterruptedException {
        mutex.acquire();
        estados[i] = HUNGRY;
        test(i);
        mutex.release();
        s[i].acquire();
    }
    
    public void putForks(int i) throws InterruptedException {
        mutex.acquire();
        estados[i] = THINKING;
        test(left(i));
        test(right(i));
        mutex.release();
    }
    
    private void test(int i) {
        if (estados[i] == HUNGRY && estados[left(i)] != EATING && estados[right(i)] != EATING) {
            estados[i] = EATING;
            vecesComido[i]++;
            s[i].release();
        }
    }
    
    private int left(int i) {
        return (i + N - 1) % N;
    }
    
    private int right(int i) {
        return (i + 1) % N;
    }
    
    public void mostrarMetricas() {
        System.out.println("\n--- Métricas de Equidad ---");
        for (int i = 0; i < N; i++) {
            System.out.println("Filósofo " + i + " comió " + vecesComido[i] + " veces.");
        }
    }
}
