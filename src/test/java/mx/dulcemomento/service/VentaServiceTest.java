package mx.dulcemomento.service;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import mx.dulcemomento.model.LineaVenta;
import org.junit.jupiter.api.Test;

class VentaServiceTest {

    private static final BigDecimal PRECIO = new BigDecimal("20.00");

    @Test
    void totalesDelDiaSumanPiezasEImporte() {
        List<LineaVenta> dia = Arrays.asList(
                new LineaVenta(1, "Vainilla ejemplo", 5, PRECIO),
                new LineaVenta(2, "Fresa ejemplo", 3, PRECIO),
                new LineaVenta(3, "Mango con chamoy ejemplo", 0, PRECIO));
        assertEquals(8, VentaService.totalPiezas(dia));
        assertEquals(new BigDecimal("160.00"), VentaService.totalImporte(dia));
    }

    @Test
    void unDiaSinVentasTotalizaCero() {
        assertEquals(0, VentaService.totalPiezas(Collections.emptyList()));
        assertEquals(0, VentaService.totalImporte(Collections.emptyList()).signum());
    }

    @Test
    void validarPiezasAceptaEnterosEnRango() {
        assertEquals(0, VentaService.validarPiezas(""));
        assertEquals(0, VentaService.validarPiezas(null));
        assertEquals(12, VentaService.validarPiezas(" 12 "));
        assertEquals(999, VentaService.validarPiezas("999"));
    }

    @Test
    void validarPiezasRechazaValoresInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> VentaService.validarPiezas("-1"));
        assertThrows(IllegalArgumentException.class, () -> VentaService.validarPiezas("1000"));
        assertThrows(IllegalArgumentException.class, () -> VentaService.validarPiezas("doce"));
        assertThrows(IllegalArgumentException.class, () -> VentaService.validarPiezas("2.5"));
    }
}
