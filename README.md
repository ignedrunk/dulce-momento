# Sistema Dulce Momento

Aplicación web para el control de **ventas, producción, costos y utilidad** de Dulce Momento, un negocio familiar de helados artesanales en El Fuerte, Sinaloa. Proyecto integrador del certificado en desarrollo de software (Universidad Tecmilenio).

> **Aviso:** este repositorio no contiene recetas ni datos reales del negocio. Los datos de ejemplo son ficticios. La publicación del código fue autorizada por la productora.

[![CI](../../actions/workflows/ci.yml/badge.svg)](../../actions/workflows/ci.yml)

## Problema que resuelve

Las ventas se anotaban en una libreta y pasaban a una hoja de cálculo solo cuando el estudiante las capturaba; no se conocía cuánto deja cada sabor ni se comparaba la producción contra las ventas. El sistema permite registrar desde el celular, en pocos toques, las ventas del día por sabor, y calcula totales, costos, márgenes y punto de equilibrio.

## Tecnologías

Java 11 · Servlets y JSP (JSTL) · patrón MVC · JDBC · MySQL 8 · Maven · Bootstrap 5 · JUnit 5 · Apache Tomcat 9.

## Arquitectura

![Arquitectura](docs/arquitectura.png)

Ver [docs/arquitectura.md](docs/arquitectura.md).

## Requisitos para ejecutarlo

- JDK 11 o superior, Maven 3.9, MySQL 8 y Apache Tomcat 9.

## Instalación

```bash
# 1. Base de datos
mysql -u root -p < db/schema.sql
mysql -u root -p < db/datos_ejemplo.sql      # solo datos ficticios

# 2. Credenciales (nunca se guardan en el repositorio)
export DM_DB_URL="jdbc:mysql://localhost:3306/dulce_momento?useUnicode=true&characterEncoding=UTF-8"
export DM_DB_USER="dulce"
export DM_DB_PASSWORD="tu-contraseña"

# 3. Compilar, probar y empaquetar
mvn clean verify
#   genera target/dulce-momento.war

# 4. Crear el primer usuario administrador (imprime el INSERT con la contraseña cifrada)
java -cp target/classes mx.dulcemomento.util.CrearUsuarioSql admin "Administrador" ADMIN
#   ejecuta en MySQL el INSERT que imprime

# 5. Copiar target/dulce-momento.war a la carpeta webapps de Tomcat y abrir http://localhost:8080/dulce-momento/
```

## Pruebas

```bash
mvn test
```

Las pruebas JUnit cubren el cifrado de contraseñas, los cálculos de costo, margen y punto de equilibrio, los totales de ventas y la existencia por sabor.

## Estructura

```
src/main/java/mx/dulcemomento/
  model/     entidades (Usuario, Sabor, LineaVenta)
  dao/       acceso a MySQL con JDBC (consultas parametrizadas)
  service/   lógica de negocio (costos, ventas, existencia)
  util/      cifrado de contraseñas y herramienta para crear usuarios
  web/       filtro de acceso y servlets (controladores)
src/main/webapp/WEB-INF/views/   páginas JSP
db/          esquema y datos de ejemplo
docs/        arquitectura, flujo de ramas e issues
scripts/     creación de issues e historial de git
```

## Flujo de trabajo

- Ramas principales: `master` (versiones estables, con etiquetas) y `develop` (integración).
- Cada requerimiento o tarea se trabaja en una rama única `feature/RF-xx-nombre` creada desde `develop` y se integra a `develop` con un pull request.
- Los requerimientos están en los issues, con descripción, análisis y solución, etiquetas y tiempo estimado; se agrupan en los milestones **Beta** y **RC / GA**.
- Detalle en [docs/flujo-git.md](docs/flujo-git.md).

## Seguridad

Contraseñas cifradas con PBKDF2; consultas parametrizadas; verificación de rol en el servidor; sesión con expiración y cookie `HttpOnly`; credenciales por variables de entorno; sin recetas almacenadas.
