package practica;

public class Proceso {
	String nombre;
    int tiempoLlegada; // en minutos desde un tiempo de referencia (ej: 0 para las 10:00)
    double duracionCPU; // minutos de CPU requeridos
    double progresoCPU; // minutos de CPU ya consumidos
    double tiempoFinalizacion; // tiempo real en que termina

    public Proceso(String nombre, int tiempoLlegada, double duracionCPU) {
        this.nombre = nombre;
        this.tiempoLlegada = tiempoLlegada;
        this.duracionCPU = duracionCPU;
        this.progresoCPU = 0.0;
        this.tiempoFinalizacion = -1; 
    }
    
    // Verifica si el proceso ha terminado
    public boolean haTerminado() {
        return progresoCPU >= duracionCPU;
    }

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getTiempoLlegada() {
		return tiempoLlegada;
	}

	public void setTiempoLlegada(int tiempoLlegada) {
		this.tiempoLlegada = tiempoLlegada;
	}

	public double getDuracionCPU() {
		return duracionCPU;
	}

	public void setDuracionCPU(double duracionCPU) {
		this.duracionCPU = duracionCPU;
	}

	public double getProgresoCPU() {
		return progresoCPU;
	}

	public void setProgresoCPU(double progresoCPU) {
		this.progresoCPU = progresoCPU;
	}

	public double getTiempoFinalizacion() {
		return tiempoFinalizacion;
	}

	public void setTiempoFinalizacion(double tiempoFinalizacion) {
		this.tiempoFinalizacion = tiempoFinalizacion;
	}
}
