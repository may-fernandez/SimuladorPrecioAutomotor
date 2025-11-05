package ar.edu.unlam.pav.automotor;

public abstract class Accesorio{	
	public abstract Double precio(Vehiculo miVehiculo);

    @Override
    public int hashCode() {
        return this.getClass().hashCode();
    }
     
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        
        if (o == null || !(o instanceof Accesorio)) return false;

        return this.getClass() == o.getClass();
    }
}