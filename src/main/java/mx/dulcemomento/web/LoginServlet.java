package mx.dulcemomento.web;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import mx.dulcemomento.dao.UsuarioDao;
import mx.dulcemomento.model.Usuario;
import mx.dulcemomento.util.PasswordHasher;

/** Inicio de sesión con usuario y contraseña; guarda el usuario y su rol en la sesión. */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final int INACTIVIDAD_SEGUNDOS = 15 * 60;
    private final UsuarioDao usuarios = new UsuarioDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String nombreUsuario = req.getParameter("usuario");
        String contrasena = req.getParameter("contrasena");
        try {
            Usuario u = (nombreUsuario == null || contrasena == null) ? null : usuarios.buscarActivo(nombreUsuario.trim());
            if (u != null && PasswordHasher.verificar(contrasena.toCharArray(), u.getHash())) {
                req.getSession(true);
                req.changeSessionId();                       // evita fijación de sesión
                HttpSession sesion = req.getSession();
                sesion.setMaxInactiveInterval(INACTIVIDAD_SEGUNDOS);
                u.setHash(null);                             // el hash no se queda en la sesión
                sesion.setAttribute("usuario", u);
                resp.sendRedirect(req.getContextPath() + "/inicio");
            } else {
                req.setAttribute("error", "Usuario o contraseña incorrectos");   // mismo mensaje en ambos casos
                req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException("No se pudo consultar el usuario", e);
        }
    }
}
