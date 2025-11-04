package filosofos;

public class Test {
    private static final int N = 5;
    private static final int TIEMPO_SIMULACION = 30000;
    
    public static void main(String[] args) {
        System.out.println("=== Simulacion Filosofos Comensales ===");
        
        Mesa mesa = new Mesa();
        Filosofo[] filosofos = new Filosofo[N];
        
        // Crear e iniciar filósofos
        for (int i = 0; i < N; i++) {
            filosofos[i] = new Filosofo(i, mesa);
            filosofos[i].start();
        }
        
        // Ejecutar por tiempo determinado
        try {
            Thread.sleep(TIEMPO_SIMULACION);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Detener simulación
        System.out.println("\nDeteniendo simulación...");
        for (Filosofo filosofo : filosofos) {
            filosofo.detener();
        }
        
        // Esperar que terminen
        for (Filosofo filosofo : filosofos) {
            try {
                filosofo.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        // Mostrar Resultados
        mesa.mostrarMetricas();
        
        System.out.println("=== Simulacion Terminada ===");
        
        // Si todo sale bien, tenes que ver esto sere deaa
    }
}
