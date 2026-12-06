package mx.dulcemomento.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import mx.dulcemomento.model.Usuario;

/** Acceso a la tabla usuario. Todas las consultas son parametrizadas (RS-02). */
public class UsuarioDao {

    public Usuario buscarActivo(String usuario) throws SQLException {
        String sql = "SELECT id, usuario, nombre, rol, hash, activo FROM usuario WHERE usuario = ? AND activo = 1";
        try (Connection c = Db.conexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                Usuario u = new Usuario();
                u.setId(rs.getLong("id"));
                u.setUsuario(rs.getString("usuario"));
                u.setNombre(rs.getString("nombre"));
                u.setRol(rs.getString("rol"));
                u.setHash(rs.getString("hash"));
                u.setActivo(rs.getBoolean("activo"));
                return u;
            }
        }
    }
}
