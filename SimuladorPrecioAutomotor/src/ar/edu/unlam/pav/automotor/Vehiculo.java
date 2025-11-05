package ar.edu.unlam.pav.automotor;

import java.util.ArrayList;
import java.util.HashSet;

public class Vehiculo implements Cotizable{
	private Double precioBase;
	private Integer cantidadDePuertas;
	private Double velocidadMaxima;
	private Double superficie;
	private Boolean deportivo;
	private static final Integer PUERTAS_MAX_DEPORTIVO = 2;
	private static final Double VELOCIDAD_MAX_DEPORTIVO = 160.0;
	private static final Double VELOCIDAD_MAX_VELOZ = 140.0;
	private Boolean veloz;
	private Boolean tieneNitro;
	
	private ArrayList<Accesorio> equipamientoAdicional = new ArrayList<>();
	private HashSet<Accesorio> equipamientoAdicionalHash = new HashSet<Accesorio>();
	
	public Vehiculo(Integer cantidadDePuertas, Double superficie, Double precio, Double velocidadMaxima) {
		this.cantidadDePuertas = cantidadDePuertas;
		this.superficie = superficie;
		this.deportivo = false;
		this.veloz = false;
		this.tieneNitro = false;
		this.precioBase = precio;
		this.velocidadMaxima = velocidadMaxima;
		
		if(verificarSiEsDeportivo()) {
			this.deportivo = true;
		}
		
		if(verificarSiEsVeloz()) {
			this.veloz = true;
		}
	}
	public void setPrecioBase(Double nuevoPrecioBase) {
		this.precioBase = nuevoPrecioBase;
	}
	
	public void setVelocidadMaxima(Double nuevaVelocidadMaxima) {
		this.velocidadMaxima = nuevaVelocidadMaxima;
		
		if(verificarSiEsDeportivo()) {
			this.deportivo = true;
		} else {
			this.deportivo = false;
		}
		
		if(this.tieneNitro || verificarSiEsVeloz()) {
			this.veloz = true;
		} else {
			this.veloz = false;
		}
	}
	public Boolean verificarSiEsDeportivo() {
		
		if(!(this.cantidadDePuertas == PUERTAS_MAX_DEPORTIVO && this.velocidadMaxima >= VELOCIDAD_MAX_DEPORTIVO))
			return false;
		
		return true;
	}
	
	public Boolean verificarSiEsVeloz() {
		
		if(!(this.velocidadMaxima >= VELOCIDAD_MAX_VELOZ))
			return false;
		
		return true;
	}
	
	public Boolean esDeportivo() {
		return this.deportivo;
	}
	
	public Boolean esVeloz() {
		return this.veloz;
	}
	
	public Double getPrecio() {
		return this.precioBase;
	}
	
	public Integer getCantidadDePuertas() {
		return this.cantidadDePuertas;
	}

	public Double getSuperficie() {
		return this.superficie;
	}

	public void instalarNitro() {
		this.veloz = true;
		this.tieneNitro = true;
	}
	
	
	public Double precioFinalConDescuentoPorcentaje(Double descuento) {
		Double precioConDescuento = 0.0;
		precioConDescuento = cotizar() - (cotizar() * descuento) / 100;
		return precioConDescuento;
	}
	
	public Double precioFinalConDescuentoImporte(Double descuento) {
		Double precioConDescuento = 0.0;
		precioConDescuento = cotizar() - descuento;
		
		if(precioConDescuento < 0.0)
			precioConDescuento = 0.0;
		
		return precioConDescuento;
	}
	
	public void agregarAccesorio(Accesorio nuevoAccesorio) {
		for(Accesorio accesorioActual: equipamientoAdicional) {
			if(accesorioActual.getClass() == nuevoAccesorio.getClass())
				return;
		}
		equipamientoAdicional.add(nuevoAccesorio);
	}

	public void agregarAccesorioHash(Accesorio nuevoAccesorio) {
		equipamientoAdicionalHash.add(nuevoAccesorio);
	}

	public double getVelocidadMaxima() {
		return this.velocidadMaxima;
	}
	
	@Override
	public Double cotizar() {
		Double precioFinal = this.precioBase;
		for(Accesorio miAccesorio: equipamientoAdicional) {
			precioFinal += miAccesorio.precio(this);
		}
		return precioFinal;
	}
	
	public Object getCantidadDeAccesorio() {
		return this.equipamientoAdicional.size();
	}
	
	public Object getCantidadDeAccesorioHash() {
		return this.equipamientoAdicionalHash.size();
	}
}
