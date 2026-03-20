package ecodelivery;

/**
 * Furgoneta a combustión.
 * Tarifa = BASE + (consumo * distanciaKm * PRECIO_COMBUSTIBLE)
 */
public class Furgoneta extends Transporte {

    private static final double TARIFA_BASE = 5.0;
    private static final double PRECIO_COMBUSTIBLE_POR_LITRO = 1.5;

    private final double consumoLitrosPorKm;

    public Furgoneta(String numeroSerie, double capacidadMaximaKg, double consumoLitrosPorKm) {
        super(numeroSerie, capacidadMaximaKg);
        this.consumoLitrosPorKm = consumoLitrosPorKm;
    }

    @Override
    public double calcularTarifaBase(double distanciaKm) {
        double recargo = consumoLitrosPorKm * distanciaKm * PRECIO_COMBUSTIBLE_POR_LITRO;
        return TARIFA_BASE + recargo;
    }

    public double getConsumoLitrosPorKm() { return consumoLitrosPorKm; }
}
