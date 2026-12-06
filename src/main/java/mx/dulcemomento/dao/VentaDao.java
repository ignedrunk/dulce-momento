package mx.dulcemomento.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mx.dulcemomento.model.LineaVenta;

/** Acceso a la tabla venta_dia: una fila por fecha y sabor. */
public class VentaDao {

    /** Guarda (o reemplaza) las piezas vendidas de cada sabor en la fecha dada, dentro de una transacción. */
    public void guardarDia(LocalDate fecha, Map<Long, Integer> piezasPorSabor, long usuarioId) throws SQLException {
        String sql = "INSERT INTO venta_dia (fecha, sabor_id, piezas, usuario_id) VALUES (?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE piezas = VALUES(piezas), usuario_id = VALUES(usuario_id)";
        try (Connection c = Db.conexion()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                for (Map.Entry<Long, Integer> e : piezasPorSabor.entrySet()) {
                    ps.setDate(1, Date.valueOf(fecha));
                    ps.setLong(2, e.getKey());
                    ps.setInt(3, e.getValue());
                    ps.setLong(4, usuarioId);
                    ps.addBatch();
                }
                ps.executeBatch();
                c.commit();
            } catch (SQLException ex) {
                c.rollback();
                throw ex;
            }
        }
    }

    /** Ventas del día por sabor activo (con 0 piezas si aún no se captura). */
    public List<LineaVenta> delDia(LocalDate fecha) throws SQLException {
        String sql = "SELECT s.id, s.nombre, s.precio, COALESCE(v.piezas, 0) AS piezas "
                + "FROM sabor s LEFT JOIN venta_dia v ON v.sabor_id = s.id AND v.fecha = ? "
                + "WHERE s.activo = 1 OR v.piezas IS NOT NULL ORDER BY s.nombre";
        List<LineaVenta> lista = new ArrayList<>();
        try (Connection c = Db.conexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(fecha));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new LineaVenta(rs.getLong("id"), rs.getString("nombre"),
                            rs.getInt("piezas"), rs.getBigDecimal("precio")));
                }
            }
        }
        return lista;
    }
}
