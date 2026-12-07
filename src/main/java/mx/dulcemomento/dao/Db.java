package mx.dulcemomento.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexión a MySQL. Las credenciales NO están en el repositorio: se leen de variables de entorno
 * DM_DB_URL, DM_DB_USER y DM_DB_PASSWORD (RS-05).
 */
public final class Db {
    static {
        // Tomcat no registra solo el driver que viene dentro del WAR: se carga de forma explícita.
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("No se encontró el driver de MySQL en WEB-INF/lib", e);
        }
    }

    private Db() { }

    public static Connection conexion() throws SQLException {
        String url = System.getenv().getOrDefault("DM_DB_URL", "jdbc:mysql://localhost:3306/dulce_momento?useUnicode=true&characterEncoding=UTF-8");
        String user = System.getenv().getOrDefault("DM_DB_USER", "dulce");
        String pass = System.getenv().getOrDefault("DM_DB_PASSWORD", "");
        return DriverManager.getConnection(url, user, pass);
    }
}
