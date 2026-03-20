package ecodelivery;

/**
 * Clase abstracta base para todos los transportes.
 * Encapsulación: numeroSerie y cargaActual son privados y controlados internamente.
 * Polimorfismo: calcularTarifaBase() es abstracto.
 * Composición: contiene un DiarioMantenimiento inseparable.
 */
public abstract class Transporte {

    // Encapsulación fuerte: private + no setter público
    private final String numeroSerie;
    private double cargaActual;

    protected double capacidadMaximaKg;
    protected boolean disponible;

    // Composición: el diario vive y muere con este objeto
    private final DiarioMantenimiento diarioMantenimiento;

    public Transporte(String numeroSerie, double capacidadMaximaKg) {
        this.numeroSerie = numeroSerie;
        this.capacidadMaximaKg = capacidadMaximaKg;
        this.cargaActual = 0.0;
        this.disponible = true;
        this.diarioMantenimiento = new DiarioMantenimiento();
        this.diarioMantenimiento.agregarEntrada("Transporte creado. Serie: " + numeroSerie);
    }

    /**
     * Intenta cargar peso al transporte.
     * El sistema rechaza sobrepasar el límite; los operarios no pueden alterar
     * la carga directamente.
     */
    public boolean cargarPeso(double pesoKg) {
        if (cargaActual + pesoKg > capacidadMaximaKg) {
            System.out.println("[ERROR] Sobrepeso en " + numeroSerie + ". Límite: "
                    + capacidadMaximaKg + " kg. Intentado: " + (cargaActual + pesoKg) + " kg.");
            return false;
        }
        cargaActual += pesoKg;
        diarioMantenimiento.agregarEntrada("Carga agregada: " + pesoKg + " kg. Total actual: " + cargaActual + " kg.");
        return true;
    }

    public void descargar() {
        diarioMantenimiento.agregarEntrada("Descarga realizada. Peso liberado: " + cargaActual + " kg.");
        cargaActual = 0.0;
    }

    /**
     * Cada subclase define su propia fórmula de tarifa. (Polimorfismo)
     */
    public abstract double calcularTarifaBase(double distanciaKm);

    // Getters (sin setters para campos protegidos)
    public String getNumeroSerie() { return numeroSerie; }
    public double getCargaActual() { return cargaActual; }
    public double getCapacidadMaximaKg() { return capacidadMaximaKg; }
    public boolean isDisponible() { return disponible; }
    public DiarioMantenimiento getDiarioMantenimiento() { return diarioMantenimiento; }

    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return "[" + getClass().getSimpleName() + " | Serie: " + numeroSerie
                + " | Carga: " + cargaActual + "/" + capacidadMaximaKg + " kg"
                + " | Disponible: " + disponible + "]";
    }
}
