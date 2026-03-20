package ecodelivery;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Procesa pedidos.txt y genera reporte_diario.txt.
 * Manejo robusto de excepciones: el sistema NO se cuelga ante errores.
 *
 * Formato de línea en pedidos.txt:
 *   SERIE_TRANSPORTE;PESO_KG;DISTANCIA_KM
 *   Ejemplo: DRONE-001;2.5;15.0
 */
public class ProcesadorPedidos {

    private final Sucursal sucursal;
    private final List<String> logReporte;

    public ProcesadorPedidos(Sucursal sucursal) {
        this.sucursal = sucursal;
        this.logReporte = new ArrayList<>();
    }

    /**
     * Lee pedidos.txt línea a línea y procesa cada pedido.
     * Errores individuales se registran y el proceso continúa.
     */
    public void procesarPedidos(String archivoPedidos) {
        logReporte.add("=== INICIO DE PROCESAMIENTO ===");
        logReporte.add("Archivo: " + archivoPedidos);
        logReporte.add("");

        File archivo = new File(archivoPedidos);

        if (!archivo.exists()) {
            String msg = "[INCIDENTE] Archivo no encontrado: " + archivoPedidos;
            logReporte.add(msg);
            System.out.println(msg);
            logReporte.add("=== FIN (sin pedidos procesados) ===");
            return;
        }

        int numeroPedido = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                linea = linea.trim();

                // Ignorar líneas vacías o comentarios
                if (linea.isEmpty() || linea.startsWith("#")) continue;

                numeroPedido++;
                procesarLinea(numeroPedido, linea);
            }
        } catch (IOException e) {
            String msg = "[INCIDENTE] Error de lectura en el archivo: " + e.getMessage();
            logReporte.add(msg);
            System.out.println(msg);
        }

        logReporte.add("");
        logReporte.add("=== TOTAL PEDIDOS PROCESADOS: " + numeroPedido + " ===");
    }

    private void procesarLinea(int numero, String linea) {
        logReporte.add("--- Pedido #" + numero + " ---");

        String[] partes = linea.split(";");

        if (partes.length != 3) {
            String msg = "  [INCIDENTE] Formato inválido: '" + linea + "'. Se esperaban 3 campos separados por ';'.";
            logReporte.add(msg);
            System.out.println(msg);
            return;
        }

        try {
            String serie = partes[0].trim();
            double pesoKg = Double.parseDouble(partes[1].trim());
            double distanciaKm = Double.parseDouble(partes[2].trim());

            Transporte transporte = sucursal.buscarPorSerie(serie);

            if (transporte == null) {
                String msg = "  [INCIDENTE] Transporte no encontrado: " + serie;
                logReporte.add(msg);
                System.out.println(msg);
                return;
            }

            if (!transporte.isDisponible()) {
                logReporte.add("  [INCIDENTE] Transporte " + serie + " no está disponible.");
                return;
            }

            boolean cargaExitosa = transporte.cargarPeso(pesoKg);

            if (!cargaExitosa) {
                String msg = "  [INCIDENTE] Pedido rechazado para " + serie
                        + ". Peso " + pesoKg + " kg excede capacidad disponible.";
                logReporte.add(msg);
                System.out.println(msg);
                return;
            }

            double tarifa = transporte.calcularTarifaBase(distanciaKm);
            logReporte.add("  Transporte: " + serie);
            logReporte.add("  Peso: " + pesoKg + " kg | Distancia: " + distanciaKm + " km");
            logReporte.add("  Tarifa calculada: $" + String.format("%.2f", tarifa));
            logReporte.add("  Estado: ENTREGADO");

            // Descargar para siguiente pedido (simulación)
            transporte.descargar();

        } catch (NumberFormatException e) {
            String msg = "  [INCIDENTE] Número inválido en la línea: '" + linea + "'. Detalle: " + e.getMessage();
            logReporte.add(msg);
            System.out.println(msg);
        }
    }

    /**
     * Escribe el reporte diario al archivo de salida.
     */
    public void generarReporte(String archivoReporte) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivoReporte))) {
            writer.write("========================================\n");
            writer.write("   REPORTE DIARIO - EcoDelivery\n");
            writer.write("========================================\n\n");

            for (String linea : logReporte) {
                writer.write(linea);
                writer.newLine();
            }

            writer.write("\n--- Estado final de la flota ---\n");
            for (Transporte t : sucursal.getTransportes()) {
                writer.write(t.toString() + "\n");
            }

            System.out.println("[Sistema] Reporte generado: " + archivoReporte);

        } catch (IOException e) {
            System.out.println("[ERROR CRÍTICO] No se pudo escribir el reporte: " + e.getMessage());
        }
    }
}
