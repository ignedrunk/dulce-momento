package mx.dulcemomento.service;

import java.math.BigDecimal;
import java.util.List;
import mx.dulcemomento.model.LineaVenta;

/** Totales de un día de ventas (RF de total del día). */
public final class VentaService {
    private VentaService() { }

    public static int totalPiezas(List<LineaVenta> lineas) {
        int total = 0;
        for (LineaVenta l : lineas) total += l.getPiezas();
        return total;
    }

    public static BigDecimal totalImporte(List<LineaVenta> lineas) {
        BigDecimal total = BigDecimal.ZERO;
        for (LineaVenta l : lineas) total = total.add(l.getImporte());
        return total;
    }

    /** Valida las piezas capturadas: entero entre 0 y 999. */
    public static int validarPiezas(String texto) {
        if (texto == null || texto.trim().isEmpty()) return 0;
        final int n;
        try {
            n = Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Las piezas deben ser un número entero");
        }
        if (n < 0 || n > 999) throw new IllegalArgumentException("Las piezas deben estar entre 0 y 999");
        return n;
    }
}
