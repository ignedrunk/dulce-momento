# Flujo de ramas y milestones

## Ramas

| Rama | Uso |
|---|---|
| `master` | Versiones estables. Solo recibe merges desde `develop` al cerrar un milestone y se etiqueta (`v0.1.0-beta.1`, `v1.0.0-rc.1`, `v1.0.0`). |
| `develop` | Integración de todo el trabajo terminado. |
| `feature/RF-xx-nombre` | Una rama única por requerimiento o tarea, creada desde `develop`. |

## Pasos para cada tarea

1. Elegir un issue y moverlo a «En progreso» en el tablero.
2. `git checkout develop && git pull && git checkout -b feature/RF-xx-nombre`.
3. Programar con pruebas JUnit; hacer commits que mencionen el issue (`Refs #n`).
4. Subir la rama y abrir un pull request hacia `develop` con `Closes #n` en la descripción.
5. Esperar a que la integración continua pase; integrar con *merge* y borrar la rama.

## Milestones

| Milestone | Contenido | Fecha propuesta |
|---|---|---|
| Beta | Oleadas 1 y 2 (acceso, catálogo, ventas, costos, producción, importación) y despliegue con HTTPS | 22 de enero de 2027 |
| RC / GA | Oleada 3 (reportes y mejoras), pruebas de aceptación con la productora y guía de uso | 12 de febrero de 2027 |

## Lo que no se cubre en la versión 1

Registrado en issues con las etiquetas `fuera de alcance v1`, `futuro` o `no se hará` (integración con WhatsApp, app nativa, programa de lealtad, facturación y pagos, módulo de recetas).
