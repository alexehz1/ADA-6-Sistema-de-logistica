package ecodelivery;

import java.util.ArrayList;
import java.util.List;

/**
 * Composición: DiarioMantenimiento existe DENTRO de Transporte.
 * Si el transporte es destruido, el diario también lo es.
 */
public class DiarioMantenimiento {

    private final List<String> entradas;

    public DiarioMantenimiento() {
        this.entradas = new ArrayList<>();
    }

    public void agregarEntrada(String entrada) {
        entradas.add(entrada);
        System.out.println("[Diario] Entrada registrada: " + entrada);
    }

    public List<String> getEntradas() {
        return new ArrayList<>(entradas);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("--- Diario de Mantenimiento ---\n");
        for (String e : entradas) {
            sb.append("  * ").append(e).append("\n");
        }
        return sb.toString();
    }
}
