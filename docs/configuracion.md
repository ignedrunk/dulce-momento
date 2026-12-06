# Configuración

## Configuración del producto

| Qué | Dónde | Valor |
|---|---|---|
| URL de la base de datos | variable de entorno `DM_DB_URL` | `jdbc:mysql://localhost:3306/dulce_momento?useUnicode=true&characterEncoding=UTF-8` |
| Usuario de la base | variable de entorno `DM_DB_USER` | `dulce` |
| Contraseña de la base | variable de entorno `DM_DB_PASSWORD` | la que definas; **nunca** se guarda en el repositorio |
| Expiración de sesión | `src/main/webapp/WEB-INF/web.xml` → `session-timeout` | 15 minutos de inactividad |
| Cookie de sesión | `web.xml` → `cookie-config` | `HttpOnly` activo; `secure` en `true` al usar HTTPS |
| Precio de venta por sabor | columna `precio` de la tabla `sabor` | por defecto $20.00 (la pantalla para cambiarlo está en el [roadmap](../ROADMAP.md)) |
| Esquema de la base | `db/schema.sql` | tablas `usuario`, `sabor`, `venta_dia`, etc. |

Las variables de entorno se definen en `bin/setenv.sh` de Tomcat (ver [instalación](instalacion.md), paso 6).

## Configuración de los requerimientos

Cada requerimiento de la Fase II es un issue del repositorio con etiquetas:

- `prioridad: debe / debería / podría` (MoSCoW).
- `oleada-1`, `oleada-2`, `oleada-3`: orden de construcción.
- `est: N h`: tiempo estimado.
- `backend`, `frontend`, `base-de-datos`, `seguridad`, `pruebas`, `despliegue`, `documentacion`: tipo de trabajo.
- `fuera de alcance v1`, `futuro`, `no se hará`: lo que no entra en la versión 1.

Los milestones **Beta** y **RC / GA** agrupan los issues por etapa. Para cambiar la prioridad o la oleada de un requerimiento basta cambiar su etiqueta en GitHub; el tablero de Zube se actualiza solo.

Los archivos de integración continua están en `.github/workflows/ci.yml` (GitHub Actions), `.travis.yml` y `.drone.yml`. Los tres ejecutan `mvn -B verify` con Java 11.
