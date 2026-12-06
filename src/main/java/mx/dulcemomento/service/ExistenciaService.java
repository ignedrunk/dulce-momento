package mx.dulcemomento.service;

/** Existencia de un sabor en el congelador (RF de producción e inventario). */
public final class ExistenciaService {
    private ExistenciaService() { }

    /** Existencia calculada = producido - vendido + ajustes (los ajustes pueden ser negativos por merma). */
    public static int existencia(int producido, int vendido, int ajustes) {
        return producido - vendido + ajustes;
    }

    /** Diferencia entre el conteo físico y la existencia calculada (negativa = faltan piezas). */
    public static int diferenciaConteo(int conteoFisico, int existenciaCalculada) {
        return conteoFisico - existenciaCalculada;
    }
}
