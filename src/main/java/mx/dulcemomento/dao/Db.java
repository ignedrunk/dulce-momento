package mx.dulcemomento.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexión a MySQL. Las credenciales NO están en el repositorio: se leen de variables de entorno
 * DM_DB_URL, DM_DB_USER y DM_DB_PASSWORD (RS-05).
 */
public final class Db {
    private Db() { }

    public static Connection conexion() throws SQLException {
        String url = System.getenv().getOrDefault("DM_DB_URL", "jdbc:mysql://localhost:3306/dulce_momento?useUnicode=true&characterEncoding=UTF-8");
        String user = System.getenv().getOrDefault("DM_DB_USER", "dulce");
        String pass = System.getenv().getOrDefault("DM_DB_PASSWORD", "");
        return DriverManager.getConnection(url, user, pass);
    }
}
