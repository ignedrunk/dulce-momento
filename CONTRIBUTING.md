# Guía de contribución

Gracias por ayudar a mejorar el Sistema Dulce Momento. Estos son los pasos para contribuir.

## 1. Clonar el repositorio

```bash
git clone https://github.com/ignedrunk/dulce-momento.git
cd dulce-momento
git checkout develop
```

Si no tienes permiso de escritura, primero haz un *fork* en GitHub y clona tu copia.

## 2. Elegir un issue

Busca uno en [Issues](https://github.com/ignedrunk/dulce-momento/issues) (por ejemplo, uno de la etiqueta `oleada-2`) y deja un comentario avisando que lo tomas.

## 3. Crear un nuevo branch

Una rama única por issue, creada desde `develop`:

```bash
git pull
git checkout -b feature/RF-12-consulta-por-fecha
```

## 4. Programar y probar

- Sigue la estructura por capas: `web` → `service` → `dao`.
- Consultas siempre con `PreparedStatement`; nunca concatenes datos del usuario en SQL.
- Cada regla de negocio nueva lleva su prueba JUnit.
- No agregues recetas, cantidades de ingredientes ni datos reales del negocio.
- Verifica antes de subir:

```bash
mvn clean verify
```

## 5. Hacer commits

Mensajes breves en español que mencionen el issue:

```bash
git add .
git commit -m "Consulta de ventas por fecha. Refs #12"
git push -u origin feature/RF-12-consulta-por-fecha
```

## 6. Enviar el pull request

En GitHub abre un pull request hacia **`develop`** (no hacia `master`) y escribe `Closes #12` en la descripción. Debe pasar la integración continua (GitHub Actions) en verde.

## 7. Esperar la revisión y el merge

El mantenedor revisa el pull request y pide cambios si hace falta. Cuando se aprueba y la integración continua está en verde, se integra con *merge* y se borra la rama. Las versiones estables se publican desde `master` con etiquetas (`v0.1.0-beta.1`, `v1.0.0-rc.1`, `v1.0.0`).

Más detalle en [docs/flujo-git.md](docs/flujo-git.md).
