# Manual del administrador

El administrador puede hacer todo lo que hace la capturista y además administrar el catálogo. La seguridad se verifica en el servidor: si un usuario sin rol de administrador intenta abrir una pantalla de administrador, el sistema la rechaza.

## Crear usuarios

Los usuarios se crean con una herramienta de línea de comandos, que cifra la contraseña antes de guardarla (ver [instalación](instalacion.md), paso 5):

```bash
java -cp target/classes mx.dulcemomento.util.CrearUsuarioSql nuevo.usuario "Nombre completo" CAPTURISTA
```

Roles: `ADMIN` y `CAPTURISTA`. La gestión de usuarios desde la pantalla está en el [roadmap](../ROADMAP.md) (RF-05).

## Catálogo de sabores

1. En el inicio toca **Catálogo de sabores**.
2. Para agregar uno, escribe el nombre, elige el tipo (CREMOSO, FRUTAL o CHILE_CHAMOY) y toca **Agregar**. Entra con el precio por defecto de $20.00, que se ve en la tabla.
3. Para dejar de ofrecer un sabor, toca **Desactivar**; ya no aparece al capturar ventas, pero sus ventas anteriores se conservan. **Activar** lo regresa.

## Respaldos y datos

- Respaldo de la base: `mysqldump -u dulce -p dulce_momento > respaldo.sql`.
- Restaurar: `mysql -u dulce -p dulce_momento < respaldo.sql`.
- El sistema no guarda recetas ni cantidades de ingredientes.

## Seguimiento del proyecto

Los requerimientos pendientes están en los [issues](https://github.com/ignedrunk/dulce-momento/issues) y en el tablero de Zube.
