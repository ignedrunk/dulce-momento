package mx.dulcemomento.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Cálculos de costo, margen y punto de equilibrio (RF de costos y reportes).
 * Se trabaja con BigDecimal y el redondeo a centavos se hace solo al mostrar el resultado.
 */
public final class CostoService {
    private CostoService() { }

    /** Costo base por pieza = costo total de la tanda / piezas de la tanda. */
    public static BigDecimal costoBasePorPieza(BigDecimal costoTanda, int piezasTanda) {
        if (piezasTanda <= 0) throw new IllegalArgumentException("Las piezas de la tanda deben ser mayores a cero");
        return costoTanda.divide(BigDecimal.valueOf(piezasTanda), 6, RoundingMode.HALF_UP);
    }

    /** Costo completo por pieza = costo base + costo adicional del sabor (ingredientes de sabor y empaque, un solo importe). */
    public static BigDecimal costoCompleto(BigDecimal costoBase, BigDecimal costoAdicional) {
        return costoBase.add(costoAdicional);
    }

    /** Utilidad por pieza = precio - costo completo. */
    public static BigDecimal margenPorPieza(BigDecimal precio, BigDecimal costoCompleto) {
        return precio.subtract(costoCompleto);
    }

    /** Margen porcentual sobre el precio, con un decimal. */
    public static BigDecimal margenPorcentaje(BigDecimal precio, BigDecimal costoCompleto) {
        if (precio.signum() == 0) throw new IllegalArgumentException("El precio no puede ser cero");
        return margenPorPieza(precio, costoCompleto)
                .multiply(BigDecimal.valueOf(100))
                .divide(precio, 1, RoundingMode.HALF_UP);
    }

    /** Helados que hay que vender al mes para cubrir los costos fijos (con dos decimales). */
    public static BigDecimal puntoEquilibrioMensual(BigDecimal costosFijosMes, BigDecimal margenPromedio) {
        if (margenPromedio.signum() <= 0) throw new IllegalArgumentException("El margen debe ser mayor a cero");
        return costosFijosMes.divide(margenPromedio, 2, RoundingMode.HALF_UP);
    }

    /** Helados por día = punto de equilibrio mensual / días de venta del mes, redondeado hacia arriba. */
    public static int puntoEquilibrioDiario(BigDecimal costosFijosMes, BigDecimal margenPromedio, int diasVenta) {
        if (diasVenta <= 0) throw new IllegalArgumentException("Los días de venta deben ser mayores a cero");
        return puntoEquilibrioMensual(costosFijosMes, margenPromedio)
                .divide(BigDecimal.valueOf(diasVenta), 0, RoundingMode.CEILING).intValue();
    }
}
