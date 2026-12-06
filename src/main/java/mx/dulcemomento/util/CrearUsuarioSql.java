package mx.dulcemomento.util;

import java.io.Console;

/**
 * Herramienta de línea de comandos: imprime el INSERT de un usuario con la contraseña cifrada,
 * para no guardar nunca contraseñas en el repositorio.
 * Uso: java -cp target/classes mx.dulcemomento.util.CrearUsuarioSql usuario "Nombre" ADMIN|CAPTURISTA
 */
public final class CrearUsuarioSql {
    private CrearUsuarioSql() { }

    public static void main(String[] args) {
        if (args.length != 3 || !(args[2].equals("ADMIN") || args[2].equals("CAPTURISTA"))) {
            System.err.println("Uso: CrearUsuarioSql usuario \"Nombre\" ADMIN|CAPTURISTA");
            System.exit(1);
        }
        Console consola = System.console();
        if (consola == null) {
            System.err.println("Se necesita una consola interactiva para escribir la contraseña.");
            System.exit(1);
        }
        char[] contrasena = consola.readPassword("Contraseña: ");
        String hash = PasswordHasher.hash(contrasena);
        System.out.printf("INSERT INTO usuario (usuario, nombre, rol, hash) VALUES ('%s', '%s', '%s', '%s');%n",
                args[0].replace("'", "''"), args[1].replace("'", "''"), args[2], hash);
    }
}
