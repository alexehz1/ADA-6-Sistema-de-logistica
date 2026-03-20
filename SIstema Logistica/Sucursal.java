package ecodelivery;

import java.util.ArrayList;
import java.util.List;

/**
 * Sucursal administra transportes. Relación de AGREGACIÓN:
 * si la sucursal cierra, los transportes no se destruyen — se reasignan.
 */
public class Sucursal {

    private final String nombre;
    private final List<Transporte> transportes;

    public Sucursal(String nombre) {
        this.nombre = nombre;
        this.transportes = new ArrayList<>();
    }

    public void agregarTransporte(Transporte t) {
        transportes.add(t);
        System.out.println("[Sucursal " + nombre + "] Transporte agregado: " + t.getNumeroSerie());
    }

    /**
     * Reasigna todos los transportes a otra sucursal antes de cerrar.
     * Los transportes sobreviven; la sucursal no.
     */
    public void cerrarYReasignarA(Sucursal destino) {
        System.out.println("[Sucursal " + nombre + "] Cerrando. Reasignando "
                + transportes.size() + " transportes a " + destino.getNombre());
        for (Transporte t : transportes) {
            destino.agregarTransporte(t);
        }
        transportes.clear();
    }

    public List<Transporte> getTransportes() { return new ArrayList<>(transportes); }
    public String getNombre() { return nombre; }

    public Transporte buscarPorSerie(String serie) {
        for (Transporte t : transportes) {
            if (t.getNumeroSerie().equals(serie)) return t;
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Sucursal: " + nombre + "\n");
        for (Transporte t : transportes) {
            sb.append("  ").append(t).append("\n");
        }
        return sb.toString();
    }
}
