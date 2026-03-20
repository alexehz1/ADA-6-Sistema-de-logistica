package ecodelivery;

/**
 * Drone de reparto.
 * Implementa Recargable (equipo eléctrico).
 * Tarifa = (pesoPaqueteKg * altitudM) / FACTOR_EFICIENCIA
 */
public class Drone extends Transporte implements Recargable {

    private static final double FACTOR_EFICIENCIA = 100.0;

    private final double altitudVueloMetros;

    public Drone(String numeroSerie, double capacidadMaximaKg, double altitudVueloMetros) {
        super(numeroSerie, capacidadMaximaKg);
        this.altitudVueloMetros = altitudVueloMetros;
    }

    /**
     * La distanciaKm no se usa en drones; la fórmula depende del peso actual y la altitud.
     */
    @Override
    public double calcularTarifaBase(double distanciaKm) {
        return (getCargaActual() * altitudVueloMetros) / FACTOR_EFICIENCIA;
    }

    @Override
    public void iniciarCargaRapida() {
        System.out.println("[CARGA RÁPIDA] Drone " + getNumeroSerie()
                + " conectado a la red eléctrica. Cargando...");
        getDiarioMantenimiento().agregarEntrada("Ciclo de carga rápida iniciado.");
    }

    public double getAltitudVueloMetros() { return altitudVueloMetros; }
}
