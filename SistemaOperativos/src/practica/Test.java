package practica;

/*
	Integrantes:
		Rosas, Serena Chiara - DNI: 44912729
		Mamani Castillo, Lautaro Rafael - DNI: 44661781

*/

public class Test {
    public static void main(String[] args) {
        //Ejercicio 1
        SimuladorMultiprogramacion simulador = new SimuladorMultiprogramacion(0.5);
        simulador.agregarProceso(new Proceso("A", 20, 2));
        simulador.agregarProceso(new Proceso("B", 21, 2));
        simulador.agregarProceso(new Proceso("C", 26, 1));
        
        //Ejercicio 2
        //SimuladorMultiprogramacion simulador = new SimuladorMultiprogramacion(0.9);
        //simulador.agregarProceso(new Proceso("A", 0, 1.380));
        //simulador.agregarProceso(new Proceso("B", 10, 0.955));
        //simulador.agregarProceso(new Proceso("C", 15, 0.665));
        //simulador.agregarProceso(new Proceso("D", 20, 1.250));
        //simulador.agregarProceso(new Proceso("E", 25, 0.960));
        
        //Ejercicio
        //SimuladorMultiprogramacion simulador = new SimuladorMultiprogramacion(0.8);
        //simulador.agregarProceso(new Proceso("A", 00, 4));
        //simulador.agregarProceso(new Proceso("B", 10, 3));
        //simulador.agregarProceso(new Proceso("C", 15, 2));
        //simulador.agregarProceso(new Proceso("D", 20, 2));
        
        // Simulación
        simulador.simular();
        
        // Mostrar
        simulador.mostrarResultados();
    }
}