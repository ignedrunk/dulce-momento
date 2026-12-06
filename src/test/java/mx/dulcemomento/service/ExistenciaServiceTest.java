package mx.dulcemomento.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExistenciaServiceTest {

    @Test
    void existenciaEsProducidoMenosVendidoMasAjustes() {
        assertEquals(30, ExistenciaService.existencia(40, 12, 2));
        assertEquals(27, ExistenciaService.existencia(40, 12, -1));
    }

    @Test
    void diferenciaNegativaSignificaPiezasFaltantes() {
        assertEquals(-3, ExistenciaService.diferenciaConteo(27, 30));
        assertEquals(0, ExistenciaService.diferenciaConteo(30, 30));
    }
}
