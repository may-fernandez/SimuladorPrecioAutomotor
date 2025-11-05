package ar.edu.unlam.pav.automotor;

public class Alarma extends Accesorio{
	private static final Double INCREMENTO_POR_DEPORTIVO = 30000.0;
	private final Double PRECIO_BASE;
	
	public Alarma(Double precioBase) {
		this.PRECIO_BASE = precioBase;
	}
	
	public Double precio(Vehiculo miVehiculo) {
		Double precioTotal = PRECIO_BASE;
		
		if(miVehiculo.esDeportivo()) {
			precioTotal += INCREMENTO_POR_DEPORTIVO;
		}
		return precioTotal;
	}

}
