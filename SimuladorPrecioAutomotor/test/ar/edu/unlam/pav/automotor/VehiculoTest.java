package ar.edu.unlam.pav.automotor;

import static org.junit.Assert.*;

import org.junit.Test;

public class VehiculoTest {

	@Test
	public void queAlCrearElVehiculoGuardeLaInformacionBasica() {
		Vehiculo miVehiculo = new Vehiculo(2, 50.0, 500000.0, 150.0);
		assertEquals(2, miVehiculo.getCantidadDePuertas(), 0.0);
		assertEquals(50.0, miVehiculo.getSuperficie(), 0.0);
		assertEquals(500000.0, miVehiculo.getPrecio(), 0.0);
		assertEquals(150.0, miVehiculo.getVelocidadMaxima(), 0.0);	
	}
	
	@Test
	public void queSegunLaVelocidadElVehiculoSeaDeportivoOVeloz() {
		Vehiculo miVehiculo = new Vehiculo(2, 50.0, 500000.0, 150.0);
		Vehiculo miVehiculo2 = new Vehiculo(2, 50.0, 500000.0, 180.0);
		assertTrue(miVehiculo.esVeloz());
		assertTrue(miVehiculo2.esDeportivo());
	}
	
	@Test
	public void queAlCambiarSuVelocidadMaximaCambieSuTipo() {
		Vehiculo miVehiculo2 = new Vehiculo(2, 50.0, 500000.0, 180.0);
		miVehiculo2.setVelocidadMaxima(141.7);
		assertFalse(miVehiculo2.esDeportivo());
		assertTrue(miVehiculo2.esVeloz());
		
		miVehiculo2.setVelocidadMaxima(30.0);
		assertFalse(miVehiculo2.esDeportivo());
		assertFalse(miVehiculo2.esVeloz());
		
		miVehiculo2.setVelocidadMaxima(200.00);
		assertTrue(miVehiculo2.esDeportivo());
		assertTrue(miVehiculo2.esVeloz());	
	}
	
	@Test
	public void queAlNoTenerDosPuertasNoPuedaSerDeportivo() {
		Vehiculo miVehiculo = new Vehiculo(1, 50.0, 500000.0, 200.0);
		Vehiculo miVehiculo2 = new Vehiculo(4, 50.0, 500000.0, 200.0);
		assertFalse(miVehiculo.esDeportivo());
		assertFalse(miVehiculo2.esDeportivo());
	}
	
	@Test
	public void simulacionFinalDeLaConsigna() {
		Vehiculo miVehiculo = new Vehiculo(4, 5.0, 5000000.0, 170.0);
		LevantaVidriosElectrico miLevantaVidrios = new LevantaVidriosElectrico(30000.0);
		Estereo miEstereo = new Estereo(15000.0, 20000.0);
		Pulido miPulido = new Pulido(25000.0);
		
		miVehiculo.agregarAccesorio(miPulido);
		miVehiculo.agregarAccesorio(miEstereo);
		miVehiculo.agregarAccesorio(miLevantaVidrios);
		
		assertEquals(5315000.0, miVehiculo.cotizar(),0.0);
		assertEquals(4783500.0, miVehiculo.precioFinalConDescuentoPorcentaje(10.0),0.0);
		assertEquals(5165000.0, miVehiculo.precioFinalConDescuentoImporte(150000.0),0.0);
	}
	
	@Test
	public void queAlAgregarUnAccesorioDuplicadoNoSePuedaAgregar() {
		Vehiculo miVehiculo = new Vehiculo(4, 5.0, 5000000.0, 170.0);
		LevantaVidriosElectrico miLevantaVidrios1 = new LevantaVidriosElectrico(30000.0);
		LevantaVidriosElectrico miLevantaVidrios2 = new LevantaVidriosElectrico(50000.0);
		
		miVehiculo.agregarAccesorioHash(miLevantaVidrios1);
		miVehiculo.agregarAccesorioHash(miLevantaVidrios2);
		
		assertEquals(1, miVehiculo.getCantidadDeAccesorioHash());
	}
}