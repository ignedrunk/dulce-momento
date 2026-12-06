-- Datos FICTICIOS de ejemplo para pruebas y demostración. No son datos reales del negocio.
USE dulce_momento;
INSERT IGNORE INTO sabor (nombre, tipo) VALUES
 ('Vainilla ejemplo','CREMOSO'),('Fresa ejemplo','FRUTAL'),('Mango con chamoy ejemplo','CHILE_CHAMOY');
-- El usuario administrador se crea con: java -cp target/classes mx.dulcemomento.util.CrearUsuarioSql admin "Administrador" ADMIN
