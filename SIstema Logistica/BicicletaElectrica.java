package ecodelivery;

/**
 * Bicicleta Eléctrica.
 * Implementa Recargable (equipo eléctrico).
 * Tarifa = distanciaKm * factorDesgaste
 */
public class BicicletaElectrica extends Transporte implements Recargable {

    private final double factorDesgasteLlantas;

    public BicicletaElectrica(String numeroSerie, double capacidadMaximaKg, double factorDesgasteLlantas) {
        super(numeroSerie, capacidadMaximaKg);
        this.factorDesgasteLlantas = factorDesgasteLlantas;
    }

    @Override
    public double calcularTarifaBase(double distanciaKm) {
        return distanciaKm * factorDesgasteLlantas;
    }

    @Override
    public void iniciarCargaRapida() {
        System.out.println("[CARGA RÁPIDA] BicicletaElectrica " + getNumeroSerie()
                + " conectada a la red eléctrica. Cargando...");
        getDiarioMantenimiento().agregarEntrada("Ciclo de carga rápida iniciado.");
    }

    public double getFactorDesgasteLlantas() { return factorDesgasteLlantas; }
}
