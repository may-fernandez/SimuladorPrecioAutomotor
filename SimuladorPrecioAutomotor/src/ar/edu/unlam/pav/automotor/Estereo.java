package ar.edu.unlam.pav.automotor;

public class Estereo extends Accesorio{
	
	private final Double PRECIO_BASE;
	private final Double PRECIO_PARLANTE;
	
	public Estereo(Double precioBase, Double precioParlante) {
		this.PRECIO_BASE = precioBase;
		this.PRECIO_PARLANTE = precioParlante;
	}
	
	public Double precio(Vehiculo miVehiculo) {
		Double precioFinal = this.PRECIO_BASE +(PRECIO_PARLANTE * miVehiculo.getCantidadDePuertas());
		return precioFinal;
	}
}