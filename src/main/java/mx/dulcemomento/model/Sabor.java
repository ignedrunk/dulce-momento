package mx.dulcemomento.model;

import java.math.BigDecimal;

/** Sabor de helado. No contiene recetas ni ingredientes (propiedad intelectual de la familia). */
public class Sabor {
    private long id;
    private String nombre;
    private String tipo;      // CREMOSO, FRUTAL, CHILE_CHAMOY
    private BigDecimal precio;
    private boolean activo;

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
