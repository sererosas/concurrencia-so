package practica;

import java.util.*;

public class SimuladorMultiprogramacion {
    private double p; // Probabilidad de E/S (ej: 0.8 para 80%)
    private List<Proceso> procesos;
    private List<Proceso> procesosActivos;
    private int tiempoActual; // Tiempo actual de la simulación en minutos
    private int indiceSigProceso; // Índice del próximo proceso por llegar

    public SimuladorMultiprogramacion(double p) {
        this.p = p;
        this.procesos = new ArrayList<>();
        this.procesosActivos = new ArrayList<>();
        this.tiempoActual = 0;
        this.indiceSigProceso = 0;
    }

    public void agregarProceso(Proceso proc) {
        procesos.add(proc);
    }

    private double calcularTasaEjecucion(int n) {
        if (n == 0) return 0.0;
        return (1 - Math.pow(p, n)) / n;
    }

    public void simular() {
        procesos.sort(Comparator.comparingInt(Proceso::getTiempoLlegada));
        System.out.println("Iniciando simulacion con p = " + p);
        
        while (hayProcesosPendientes()) {
            // Agregar nuevos procesos (igual que antes)
            while (indiceSigProceso < procesos.size() && 
                   procesos.get(indiceSigProceso).getTiempoLlegada() <= tiempoActual) {
                Proceso nuevo = procesos.get(indiceSigProceso);
                procesosActivos.add(nuevo);
                System.out.println("Tiempo " + tiempoActual + ": Llega " + nuevo.getNombre());
                indiceSigProceso++;
            }
            
            if (procesosActivos.isEmpty()) {
                if (indiceSigProceso < procesos.size()) {
                    tiempoActual = procesos.get(indiceSigProceso).getTiempoLlegada();
                    continue;
                } else {
                    break;
                }
            }
            // esto es nuevo 
            double tiempoRestante = 1.0;
            
            while (tiempoRestante > 0 && !procesosActivos.isEmpty()) {
                int n = procesosActivos.size();
                double tasa = calcularTasaEjecucion(n);
                
                // Encontrar el proceso que terminará primero
                double menorTiempo = Double.MAX_VALUE;
                Proceso proximoATerminar = null;
                
                for (Proceso proc : procesosActivos) {
                    if (!proc.haTerminado()) {
                        double falta = proc.getDuracionCPU() - proc.getProgresoCPU();
                        double tiempoNecesario = falta / tasa;
                        if (tiempoNecesario < menorTiempo) {
                            menorTiempo = tiempoNecesario;
                            proximoATerminar = proc;
                        }
                    }
                }
                
                if (menorTiempo <= tiempoRestante) {
                    // Aplicar avance hasta que el proceso termine
                    double avance = tasa * menorTiempo;
                    for (Proceso proc : procesosActivos) {
                        if (!proc.haTerminado()) {
                            proc.setProgresoCPU(proc.getProgresoCPU() + avance);
                        }
                    }
                    
                    // Remover proceso terminado
                    proximoATerminar.setTiempoFinalizacion(tiempoActual + (1.0 - tiempoRestante) + menorTiempo);
                    System.out.println("  -> " + proximoATerminar.getNombre() + " termina en t=" + (tiempoActual + (1.0 - tiempoRestante) + menorTiempo));
                    procesosActivos.remove(proximoATerminar);
                    
                    tiempoRestante -= menorTiempo;
                } else {
                    // Aplicar avance completo del tiempo restante
                    double avance = tasa * tiempoRestante;
                    for (Proceso proc : procesosActivos) {
                        if (!proc.haTerminado()) {
                            proc.setProgresoCPU(proc.getProgresoCPU() + avance);
                        }
                    }
                    tiempoRestante = 0;
                }
            }
            tiempoActual += 1.0;
        }
        System.out.println("Simulacion completada.");
    }

    private boolean hayProcesosPendientes() {
        for (Proceso proc : procesos) {
            if (!proc.haTerminado()) {
                return true;
            }
        }
        return false;
    }

    public void mostrarResultados() {
        System.out.println("\n=== RESULTADOS: ===");
        for (Proceso proc : procesos) {
            double tiempoFinal = proc.getTiempoFinalizacion();
            int hora = 10 + (int)tiempoFinal / 60;
            int minuto = (int)tiempoFinal % 60;
            int segundos = (int)((tiempoFinal - (int)tiempoFinal) * 60);
            
            System.out.printf("%s: %.3f/%.3f minCPU -> Termina a las %02d:%02d:%02d (t=%.3f)%n", 
                proc.getNombre(), proc.getProgresoCPU(), proc.getDuracionCPU(), 
                hora, minuto, segundos, tiempoFinal);
        }
    }
}