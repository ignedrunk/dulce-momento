# Arquitectura de la solución

![Arquitectura](arquitectura.png)

## Componentes

| Componente | Tecnología | Función |
|---|---|---|
| Clientes | Chrome en celular Android (Capturista) y laptop (Administrador) | Interfaz web responsiva. |
| Servidor web | Nginx como proxy inverso | Termina HTTPS (TLS) y reenvía a Tomcat por HTTP interno. |
| Servidor de aplicaciones | Apache Tomcat 9 con Java 11 | Ejecuta `dulce-momento.war`: filtro de acceso, servlets (controladores), JSP/JSTL (vistas) y servicios. |
| Acceso a datos | DAO con JDBC | Consultas parametrizadas hacia MySQL. |
| Servidor de base de datos | MySQL 8 | Usuarios, sabores, ventas por día, costos, tandas y bitácora. No guarda recetas. |
| Repositorio | GitHub | Código, ramas `develop` y `master`, issues, milestones y pull requests. |
| Integración continua | GitHub Actions (también hay configuración para Travis-CI y Drone) | En cada push y pull request ejecuta `mvn verify` (compila y corre JUnit). |
| Tablero | Zube o Trello | Tablero de tareas sincronizado con los issues. |

## Capas de la aplicación (MVC)

`Filtro de acceso` → `Servlet (controlador)` → `Servicio (lógica)` → `DAO (JDBC)` → `MySQL`, y el servlet entrega los datos a una `JSP (vista)`.

## Decisiones

- **Proxy inverso con HTTPS**: protege las contraseñas en tránsito (RS-04) y deja a Tomcat sin exposición directa.
- **Credenciales por variables de entorno**: no se guardan en el repositorio (RS-05).
- **Despliegue manual del `.war`**: suficiente para un solo servidor; automatizarlo queda como mejora.
- **El lugar físico del servidor** (computadora propia o servicio en la nube) se decide según costo; la arquitectura no cambia.
