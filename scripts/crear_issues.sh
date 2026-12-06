#!/usr/bin/env bash
# Crea etiquetas, milestones e issues del proyecto en GitHub a partir de scripts/issues.tsv y docs/issues/*.md.
# Requisitos: GitHub CLI (gh) con sesión iniciada (gh auth login), ejecutar dentro del repositorio clonado
# y con un repositorio NUEVO (sin issues) para que los números coincidan con los del documento.
set -euo pipefail
cd "$(dirname "$0")/.."

REPO=$(gh repo view --json nameWithOwner -q .nameWithOwner)
echo "Repositorio: $REPO"

echo "== Milestones =="
gh api "repos/$REPO/milestones" -f title="Beta" -f state=open -f due_on="2027-01-22T23:59:00Z" \
   -f description="Oleadas 1 y 2: acceso, catálogo, ventas, costos, producción, importación y despliegue." >/dev/null || true
gh api "repos/$REPO/milestones" -f title="RC / GA" -f state=open -f due_on="2027-02-12T23:59:00Z" \
   -f description="Oleada 3: reportes y mejoras; candidato a versión final y versión final (GA)." >/dev/null || true

echo "== Etiquetas =="
declare -A vistas
while IFS=$'\t' read -r num titulo etiquetas milestone archivo accion; do
  IFS=';' read -ra L <<< "$etiquetas"
  for e in "${L[@]}"; do
    [[ -n "${vistas[$e]:-}" ]] && continue
    vistas[$e]=1
    case "$e" in
      prioridad:*debe) color="B60205";; prioridad:*debería) color="D93F0B";; prioridad:*podría) color="FBCA04";;
      oleada-*) color="0E8A16";; est:*) color="C5DEF5";; elemento:*) color="1D76DB";;
      "fuera de alcance v1"|"no se hará"|futuro) color="BFBFBF";; *) color="5319E7";;
    esac
    gh label create "$e" --color "$color" --force >/dev/null || echo "No se pudo crear la etiqueta: [$e]"
  done
done < scripts/issues.tsv

echo "== Issues =="
while IFS=$'\t' read -r num titulo etiquetas milestone archivo accion; do
  args=(--title "$titulo" --body-file "docs/issues/$archivo")
  IFS=';' read -ra L <<< "$etiquetas"
  for e in "${L[@]}"; do args+=(--label "$e"); done
  [[ -n "$milestone" ]] && args+=(--milestone "$milestone")
  url=$(gh issue create "${args[@]}")
  creado=${url##*/}
  [[ "$creado" != "$num" ]] && echo "AVISO: se esperaba el issue #$num y se creó el #$creado"
  echo "#$creado  $titulo"
  if [[ "$accion" == "cerrar" ]]; then
    gh issue close "$creado" --comment "Implementado en la rama develop (primer incremento). Ver la sección Avance del issue." >/dev/null
  fi
done < scripts/issues.tsv
echo "Listo."
