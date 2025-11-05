package ar.edu.unlam.pav.automotor;

public class Pulido extends Accesorio{
	
	private final Double PRECIO_BASE;
	private static final Double INCREMENTO_POR_VELOZ = 5000.0;
	private static final Double PRECIO_MAX_DE_PULIDO = 100000.0;
	
	public Pulido(Double precioBase) {
		this.PRECIO_BASE = precioBase;
	}
	
	public Double precio(Vehiculo miVehiculo) {
		Double precioTotal = this.PRECIO_BASE;
		
		if(miVehiculo.esVeloz()) {
			precioTotal += INCREMENTO_POR_VELOZ;
		}
		
		precioTotal *= miVehiculo.getSuperficie();
		
		if(precioTotal > PRECIO_MAX_DE_PULIDO) {
			precioTotal = PRECIO_MAX_DE_PULIDO;
		}
		
		return precioTotal;
	}
}