package mx.dulcemomento.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import mx.dulcemomento.model.Sabor;

/** Acceso a la tabla sabor (catálogo). Baja lógica: nunca se borran sabores con ventas. */
public class SaborDao {

    public List<Sabor> listar(boolean soloActivos) throws SQLException {
        String sql = "SELECT id, nombre, tipo, precio, activo FROM sabor"
                + (soloActivos ? " WHERE activo = 1" : "") + " ORDER BY nombre";
        List<Sabor> lista = new ArrayList<>();
        try (Connection c = Db.conexion(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Sabor s = new Sabor();
                s.setId(rs.getLong("id"));
                s.setNombre(rs.getString("nombre"));
                s.setTipo(rs.getString("tipo"));
                s.setPrecio(rs.getBigDecimal("precio"));
                s.setActivo(rs.getBoolean("activo"));
                lista.add(s);
            }
        }
        return lista;
    }

    public void crear(String nombre, String tipo) throws SQLException {
        String sql = "INSERT INTO sabor (nombre, tipo, precio, activo) VALUES (?, ?, 20.00, 1)";
        try (Connection c = Db.conexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, tipo);
            ps.executeUpdate();
        }
    }

    public void cambiarEstado(long id, boolean activo) throws SQLException {
        String sql = "UPDATE sabor SET activo = ? WHERE id = ?";
        try (Connection c = Db.conexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setBoolean(1, activo);
            ps.setLong(2, id);
            ps.executeUpdate();
        }
    }
}
