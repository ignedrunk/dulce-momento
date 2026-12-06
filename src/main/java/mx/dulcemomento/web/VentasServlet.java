package mx.dulcemomento.web;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import mx.dulcemomento.dao.VentaDao;
import mx.dulcemomento.model.LineaVenta;
import mx.dulcemomento.model.Usuario;
import mx.dulcemomento.service.VentaService;

/** Captura de las ventas del día por sabor y total del día (Administrador y Capturista). */
@WebServlet("/ventas")
public class VentasServlet extends HttpServlet {
    private final VentaDao dao = new VentaDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        mostrar(req, resp, fechaDe(req.getParameter("fecha")), null);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        LocalDate fecha = fechaDe(req.getParameter("fecha"));
        Usuario u = (Usuario) req.getSession().getAttribute("usuario");
        try {
            Map<Long, Integer> piezas = new LinkedHashMap<>();
            for (LineaVenta l : dao.delDia(fecha)) {
                piezas.put(l.getSaborId(), VentaService.validarPiezas(req.getParameter("s" + l.getSaborId())));
            }
            dao.guardarDia(fecha, piezas, u.getId());
            mostrar(req, resp, fecha, "Ventas guardadas");
        } catch (IllegalArgumentException e) {
            mostrar(req, resp, fecha, null, e.getMessage());
        } catch (SQLException e) {
            throw new ServletException("No se pudieron guardar las ventas", e);
        }
    }

    private void mostrar(HttpServletRequest req, HttpServletResponse resp, LocalDate fecha, String ok) throws ServletException, IOException {
        mostrar(req, resp, fecha, ok, null);
    }

    private void mostrar(HttpServletRequest req, HttpServletResponse resp, LocalDate fecha, String ok, String error) throws ServletException, IOException {
        try {
            List<LineaVenta> lineas = dao.delDia(fecha);
            req.setAttribute("fecha", fecha);
            req.setAttribute("lineas", lineas);
            req.setAttribute("totalPiezas", VentaService.totalPiezas(lineas));
            req.setAttribute("totalImporte", VentaService.totalImporte(lineas));
            req.setAttribute("ok", ok);
            req.setAttribute("error", error);
            req.getRequestDispatcher("/WEB-INF/views/ventas.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("No se pudieron leer las ventas", e);
        }
    }

    private static LocalDate fechaDe(String texto) {
        try {
            return (texto == null || texto.isEmpty()) ? LocalDate.now() : LocalDate.parse(texto);
        } catch (DateTimeParseException e) {
            return LocalDate.now();
        }
    }
}
