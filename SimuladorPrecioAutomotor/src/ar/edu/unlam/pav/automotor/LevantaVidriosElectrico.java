package ar.edu.unlam.pav.automotor;

public class LevantaVidriosElectrico extends Accesorio{
	
	private final Double PRECIO_BASE;
	
	public LevantaVidriosElectrico(Double precioBase) {
		this.PRECIO_BASE = precioBase; 
	}
	
	public Double precio(Vehiculo miVehiculo){
		Double precioFinal =  PRECIO_BASE * miVehiculo.getCantidadDePuertas();
		return precioFinal;
	}
}