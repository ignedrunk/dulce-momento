package mx.dulcemomento.model;

import java.math.BigDecimal;

/** Piezas vendidas de un sabor en un día, con el precio unitario aplicado. */
public class LineaVenta {
    private final long saborId;
    private final String sabor;
    private final int piezas;
    private final BigDecimal precio;

    public LineaVenta(long saborId, String sabor, int piezas, BigDecimal precio) {
        this.saborId = saborId;
        this.sabor = sabor;
        this.piezas = piezas;
        this.precio = precio;
    }

    public long getSaborId() { return saborId; }
    public String getSabor() { return sabor; }
    public int getPiezas() { return piezas; }
    public BigDecimal getPrecio() { return precio; }
    public BigDecimal getImporte() { return precio.multiply(BigDecimal.valueOf(piezas)); }
}
