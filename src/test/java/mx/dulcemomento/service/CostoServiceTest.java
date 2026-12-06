package mx.dulcemomento.service;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

/** Datos ficticios de ejemplo (no son costos reales del negocio). */
class CostoServiceTest {

    private static BigDecimal bd(String v) { return new BigDecimal(v); }

    @Test
    void costoBasePorPiezaDivideLaTandaEntreSusPiezas() {
        assertEquals(bd("5.00"), CostoService.costoBasePorPieza(bd("200"), 40).setScale(2));
    }

    @Test
    void costoBaseConDecimalesSeRedondeaHastaMostrar() {
        assertEquals(bd("6.28"), CostoService.costoBasePorPieza(bd("251"), 40).setScale(2, java.math.RoundingMode.HALF_UP));
    }

    @Test
    void piezasEnCeroEsUnError() {
        assertThrows(IllegalArgumentException.class, () -> CostoService.costoBasePorPieza(bd("200"), 0));
    }

    @Test
    void costoCompletoSumaBaseYAdicional() {
        assertEquals(bd("7.50"), CostoService.costoCompleto(bd("5.00"), bd("2.50")));
    }

    @Test
    void margenYPorcentaje() {
        BigDecimal costo = bd("7.50");
        assertEquals(bd("12.50"), CostoService.margenPorPieza(bd("20"), costo));
        assertEquals(bd("62.5"), CostoService.margenPorcentaje(bd("20"), costo));
    }

    @Test
    void puntoEquilibrioMensualYDiario() {
        assertEquals(bd("10.00"), CostoService.puntoEquilibrioMensual(bd("150"), bd("15")));
        assertEquals(1, CostoService.puntoEquilibrioDiario(bd("150"), bd("15"), 30));  // 10 / 30 = 0.33 -> 1 por día
        assertEquals(4, CostoService.puntoEquilibrioDiario(bd("1500"), bd("12.5"), 30)); // 120 / 30 = 4
    }

    @Test
    void margenCeroOMenosNoPermitePuntoDeEquilibrio() {
        assertThrows(IllegalArgumentException.class, () -> CostoService.puntoEquilibrioMensual(bd("150"), BigDecimal.ZERO));
    }
}
