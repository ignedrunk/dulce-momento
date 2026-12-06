package mx.dulcemomento.web;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import mx.dulcemomento.dao.SaborDao;
import mx.dulcemomento.model.Usuario;

/** Catálogo de sabores: lista, alta y activar/desactivar. Solo para el Administrador (RS-03). */
@WebServlet("/sabores")
public class SaboresServlet extends HttpServlet {
    private static final List<String> TIPOS = Arrays.asList("CREMOSO", "FRUTAL", "CHILE_CHAMOY");
    private final SaborDao dao = new SaborDao();

    private boolean permitido(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Usuario u = (Usuario) req.getSession().getAttribute("usuario");
        if (u == null || !u.esAdmin()) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return false;
        }
        return true;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!permitido(req, resp)) return;
        try {
            req.setAttribute("sabores", dao.listar(false));
            req.setAttribute("tipos", TIPOS);
            req.getRequestDispatcher("/WEB-INF/views/sabores.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("No se pudo leer el catálogo", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!permitido(req, resp)) return;
        req.setCharacterEncoding("UTF-8");
        try {
            String accion = req.getParameter("accion");
            if ("crear".equals(accion)) {
                String nombre = req.getParameter("nombre") == null ? "" : req.getParameter("nombre").trim();
                String tipo = req.getParameter("tipo");
                if (!nombre.isEmpty() && nombre.length() <= 60 && TIPOS.contains(tipo)) dao.crear(nombre, tipo);
            } else if ("estado".equals(accion)) {
                dao.cambiarEstado(Long.parseLong(req.getParameter("id")), "1".equals(req.getParameter("activo")));
            }
            resp.sendRedirect(req.getContextPath() + "/sabores");
        } catch (SQLException | NumberFormatException e) {
            throw new ServletException("No se pudo guardar el sabor", e);
        }
    }
}
