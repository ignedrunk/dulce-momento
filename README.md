# Sistema Dulce Momento

[![CI](../../actions/workflows/ci.yml/badge.svg)](../../actions/workflows/ci.yml)

Aplicación web para el control de **ventas, producción, costos y utilidad** de Dulce Momento, un negocio familiar de helados artesanales en El Fuerte, Sinaloa. Proyecto integrador del certificado en desarrollo de software (Universidad Tecmilenio, Campus Los Mochis).

> **Aviso:** este repositorio no contiene recetas ni datos reales del negocio. Los datos de ejemplo son ficticios. La publicación del código fue autorizada por la productora.

## Tabla de contenidos

1. [Resumen ejecutivo](#resumen-ejecutivo)
2. [Requerimientos del sistema](#requerimientos-del-sistema)
3. [Instalación](docs/instalacion.md)
4. [Configuración](docs/configuracion.md)
5. Uso
   - [Manual del usuario final (capturista)](docs/manual-usuario.md)
   - [Manual del administrador](docs/manual-administrador.md)
6. [Contribución](CONTRIBUTING.md)
7. [Roadmap](ROADMAP.md)
8. [Arquitectura](docs/arquitectura.md) · [Flujo de ramas](docs/flujo-git.md)
9. [Descargar el WAR ya compilado](#descargar-el-war)

## Resumen ejecutivo

### Descripción

Sistema web responsivo (se usa desde el celular y desde la laptop) que reemplaza la libreta y la hoja de cálculo del negocio. Está hecho en Java con Servlets/JSP y MySQL.

### Problema identificado

Las ventas se anotaban en una libreta y pasaban a una hoja de cálculo solo cuando el estudiante las capturaba. No se sabía cuánto deja cada sabor ni se comparaba lo producido contra lo vendido, y los datos podían perderse o capturarse tarde.

### Solución

La capturista registra en pocos toques las ventas del día por sabor. El sistema guarda los datos por usuario y fecha, y está diseñado para calcular totales, costos, margen y punto de equilibrio (servicios ya programados y probados con JUnit; sus pantallas están en el [roadmap](ROADMAP.md)).

**Estado actual (versión 0.1.0-beta.1):** inicio de sesión con roles, catálogo de sabores (administrador) y registro de ventas del día. El resto de los requerimientos está en los issues con milestones Beta y RC / GA.

### Arquitectura

![Arquitectura](docs/arquitectura.png)

Navegador (celular o laptop) → Nginx con HTTPS → Tomcat 9 (filtro de acceso, servlets, JSP, servicios, DAO con JDBC) → MySQL 8. Detalle en [docs/arquitectura.md](docs/arquitectura.md).

### Tecnologías

Java 11 · Servlets y JSP (JSTL) · patrón MVC · JDBC · MySQL 8 · Maven · Bootstrap 5 · JUnit 5 · Apache Tomcat 9 · GitHub Actions.

## Requerimientos del sistema

| Componente | Versión |
|---|---|
| Servidor de aplicaciones | Apache Tomcat 9.x (Servlet 4.0) |
| Servidor web (producción) | Nginx como proxy inverso con HTTPS (opcional en pruebas locales) |
| Base de datos | MySQL 8.0 o superior |
| Java | JDK 11 o superior |
| Compilación | Maven 3.9 |
| Paquetes adicionales | Se descargan solos con Maven: JSTL, driver `mysql-connector-j`, JUnit 5 |
| Navegador | Chrome actual (celular Android o laptop) |

## Descargar el WAR

Cada ejecución correcta de la integración continua publica `dulce-momento.war` como artefacto: en la pestaña **Actions**, abre la última ejecución en verde y descarga **dulce-momento-war** al final de la página. Después sigue la [guía de instalación](docs/instalacion.md) desde el paso de la base de datos.

## Pruebas

```bash
mvn test     # pruebas JUnit
mvn verify   # compila, prueba y empaqueta target/dulce-momento.war
```

Las pruebas JUnit cubren el cifrado de contraseñas, los cálculos de costo, margen y punto de equilibrio, los totales de ventas y la existencia por sabor (18 pruebas).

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
docs/        instalación, configuración, manuales, arquitectura, flujo de ramas e issues
scripts/     creación de issues e historial de git
```

## Seguridad

Contraseñas cifradas con PBKDF2; consultas parametrizadas; verificación de rol en el servidor; sesión con expiración de 15 minutos y cookie `HttpOnly`; credenciales por variables de entorno; sin recetas almacenadas.

## Licencia y autoría

Proyecto académico de Jorge Luis Hernández Vázquez. El nombre y los datos del negocio pertenecen a Dulce Momento.
