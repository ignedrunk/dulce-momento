# Instalación

Guía para Ubuntu Linux. Funciona igual en otras distribuciones cambiando el instalador de paquetes.

## 1. Ambiente de desarrollo

```bash
sudo apt update
sudo apt install -y openjdk-11-jdk maven mysql-server git
java -version     # debe decir 11
mvn -version
git clone https://github.com/ignedrunk/dulce-momento.git
cd dulce-momento
git checkout develop
```

## 2. Base de datos

```bash
sudo mysql < db/schema.sql
sudo mysql < db/datos_ejemplo.sql      # solo datos ficticios
sudo mysql -e "CREATE USER IF NOT EXISTS 'dulce'@'localhost' IDENTIFIED BY 'CAMBIA-ESTA-CLAVE';
               GRANT ALL ON dulce_momento.* TO 'dulce'@'localhost'; FLUSH PRIVILEGES;"
```

## 3. Ejecutar las pruebas manualmente

```bash
mvn test
```

Las pruebas no necesitan la base de datos. Al final debe aparecer `BUILD SUCCESS` y `Tests run: 18, Failures: 0`.

## 4. Compilar el WAR

```bash
mvn clean verify
ls target/dulce-momento.war
```

(Si prefieres no compilar, descarga el WAR desde la pestaña **Actions** del repositorio; ver el README.)

## 5. Crear el primer usuario administrador

```bash
java -cp target/classes mx.dulcemomento.util.CrearUsuarioSql admin "Administrador" ADMIN
```

La herramienta pide la contraseña y imprime un `INSERT` con la contraseña ya cifrada. Cópialo y ejecútalo:

```bash
sudo mysql dulce_momento
mysql> INSERT INTO usuario ... ;   -- pega aquí el INSERT que imprimió
```

Para la capturista, repite con rol `CAPTURISTA`.

## 6. Implementar en un Tomcat local

```bash
cd ~
wget https://archive.apache.org/dist/tomcat/tomcat-9/v9.0.98/bin/apache-tomcat-9.0.98.tar.gz
tar xzf apache-tomcat-9.0.98.tar.gz
cd apache-tomcat-9.0.98

# credenciales de la base de datos (ver docs/configuracion.md)
cat > bin/setenv.sh <<'ENV'
export DM_DB_URL="jdbc:mysql://localhost:3306/dulce_momento?useUnicode=true&characterEncoding=UTF-8"
export DM_DB_USER="dulce"
export DM_DB_PASSWORD="CAMBIA-ESTA-CLAVE"
ENV
chmod +x bin/*.sh

cp ~/dulce-momento/target/dulce-momento.war webapps/
bin/startup.sh
```

Abre <http://localhost:8080/dulce-momento/> e inicia sesión. Para detenerlo: `bin/shutdown.sh`.

## 7. Implementar en producción (nube o servidor propio)

El WAR corre en cualquier servidor con Tomcat 9, Java 11 y MySQL 8 (por ejemplo, una máquina virtual en la nube o una computadora del negocio). Pasos adicionales:

1. Instalar Nginx como proxy inverso que reenvíe `https://tu-dominio` a `http://localhost:8080/dulce-momento/`, con certificado TLS (por ejemplo, Let's Encrypt).
2. Cambiar `<secure>false</secure>` a `true` en `src/main/webapp/WEB-INF/web.xml` y recompilar, para que la cookie de sesión solo viaje por HTTPS.
3. Dejar abierto solo el puerto 443; el 8080 y el 3306 deben quedar cerrados al exterior.
4. Programar un respaldo diario de la base (`mysqldump dulce_momento`).

Esta etapa corresponde al issue de despliegue con HTTPS (T-01).
