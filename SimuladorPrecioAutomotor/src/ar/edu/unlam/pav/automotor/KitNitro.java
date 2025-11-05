package ar.edu.unlam.pav.automotor;

public class KitNitro extends Accesorio {
	
	private final Double PRECIO_BASE;
	
	public KitNitro(Double precioBase) {
		this.PRECIO_BASE = precioBase;
	}
	
	public Double precio(Vehiculo miVehiculo) {
		Double precioAumentado = miVehiculo.getPrecio() + this.PRECIO_BASE;
		miVehiculo.setPrecioBase(precioAumentado);
		miVehiculo.instalarNitro();
		return 0.0;
	}
}
