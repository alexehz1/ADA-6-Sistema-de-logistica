package ecodelivery;

/**
 * Clase principal - punto de entrada de EcoDelivery.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== EcoDelivery - Sistema de Gestión de Flota ===\n");

        // --- Crear transportes ---
        Drone drone1 = new Drone("DRONE-001", 5.0, 120.0);
        Drone drone2 = new Drone("DRONE-002", 3.0, 80.0);
        BicicletaElectrica bici1 = new BicicletaElectrica("BICI-001", 20.0, 0.8);
        Furgoneta furgon1 = new Furgoneta("FURG-001", 500.0, 0.12);

        // --- Crear sucursal y agregar transportes (AGREGACIÓN) ---
        Sucursal sucursalNorte = new Sucursal("Norte");
        sucursalNorte.agregarTransporte(drone1);
        sucursalNorte.agregarTransporte(drone2);
        sucursalNorte.agregarTransporte(bici1);
        sucursalNorte.agregarTransporte(furgon1);

        System.out.println();

        // --- Polimorfismo: calcular tarifas ---
        System.out.println("=== Prueba de Tarifas (Polimorfismo) ===");
        drone1.cargarPeso(2.5);
        System.out.printf("Tarifa DRONE-001: $%.2f%n", drone1.calcularTarifaBase(10));
        drone1.descargar();

        bici1.cargarPeso(15.0);
        System.out.printf("Tarifa BICI-001: $%.2f%n", bici1.calcularTarifaBase(12));
        bici1.descargar();

        furgon1.cargarPeso(200.0);
        System.out.printf("Tarifa FURG-001: $%.2f%n", furgon1.calcularTarifaBase(30));
        furgon1.descargar();

        System.out.println();

        // --- Interfaz Recargable ---
        System.out.println("=== Carga Rápida (Interface Recargable) ===");
        // Cualquier equipo Recargable, sin importar si vuela o rueda
        Recargable[] electricos = { drone1, drone2, bici1 };
        for (Recargable equipo : electricos) {
            equipo.iniciarCargaRapida();
        }

        System.out.println();

        // --- Intento de sobrepeso (Encapsulación) ---
        System.out.println("=== Prueba de Encapsulación / Sobrepeso ===");
        drone1.cargarPeso(10.0); // Excede capacidad de 5 kg

        System.out.println();

        // --- Agregación: reasignación al cerrar sucursal ---
        System.out.println("=== Cierre y Reasignación (Agregación) ===");
        Sucursal sucursalSur = new Sucursal("Sur");
        sucursalNorte.cerrarYReasignarA(sucursalSur);
        System.out.println(sucursalSur);

        // --- Procesamiento de pedidos y reporte ---
        System.out.println("=== Procesamiento de Pedidos ===");
        ProcesadorPedidos procesador = new ProcesadorPedidos(sucursalSur);
        procesador.procesarPedidos("pedidos.txt");
        procesador.generarReporte("reporte_diario.txt");

        System.out.println("\n=== Sistema finalizado correctamente ===");
    }
}
