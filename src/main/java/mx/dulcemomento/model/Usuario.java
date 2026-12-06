package mx.dulcemomento.model;

/** Usuario del sistema. Rol: ADMIN (todas las funciones) o CAPTURISTA (solo ventas y producción). */
public class Usuario {
    public static final String ADMIN = "ADMIN";
    public static final String CAPTURISTA = "CAPTURISTA";

    private long id;
    private String usuario;
    private String nombre;
    private String rol;
    private String hash;
    private boolean activo;

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public String getHash() { return hash; }
    public void setHash(String hash) { this.hash = hash; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public boolean esAdmin() { return ADMIN.equals(rol); }
}
