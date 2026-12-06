#!/usr/bin/env bash
# Crea el historial de git del proyecto con las ramas master y develop y una rama feature/* por tarea,
# integradas a develop con merge (flujo del proyecto). Los commits quedan con TU nombre y correo de git.
# Antes: git config --global user.name "Tu Nombre" ; git config --global user.email "tu-correo@..."
# Uso (en la carpeta del proyecto, sin carpeta .git): bash scripts/inicializar_git.sh
set -euo pipefail
cd "$(dirname "$0")/.."
[[ -d .git ]] && { echo "Ya existe .git; este script es solo para un proyecto nuevo."; exit 1; }
git config user.name >/dev/null || { echo "Configura user.name y user.email de git primero."; exit 1; }

git init -q -b master
git add README.md .gitignore
git commit -q -m "Commit inicial: README y .gitignore"
git checkout -q -b develop

feature() {   # feature <rama> <mensaje> <rutas...>
  local rama=$1 msg=$2; shift 2
  git checkout -q -b "$rama" develop
  git add "$@"
  git commit -q -m "$msg"
  git checkout -q develop
  git merge -q --no-ff "$rama" -m "Merge branch '$rama' into develop"
  echo "  integrada: $rama"
}

feature feature/base-proyecto "Estructura Maven, web.xml y esquema de base de datos" \
  pom.xml src/main/webapp/WEB-INF/web.xml db
feature feature/RF-02-acceso-por-rol "RF-01 a RF-04: inicio de sesión, roles, cierre de sesión y pantalla de inicio (Refs #1 #2 #3 #4)" \
  src/main/java/mx/dulcemomento/model/Usuario.java src/main/java/mx/dulcemomento/util \
  src/main/java/mx/dulcemomento/dao/Db.java src/main/java/mx/dulcemomento/dao/UsuarioDao.java \
  src/main/java/mx/dulcemomento/web/AuthFilter.java src/main/java/mx/dulcemomento/web/LoginServlet.java \
  src/main/java/mx/dulcemomento/web/LogoutServlet.java src/main/java/mx/dulcemomento/web/InicioServlet.java \
  src/main/webapp/WEB-INF/views/login.jsp src/main/webapp/WEB-INF/views/inicio.jsp \
  src/test/java/mx/dulcemomento/util
feature feature/RF-06-catalogo-sabores "RF-06 y RF-08: catálogo de sabores con alta y baja lógica (Refs #6 #8)" \
  src/main/java/mx/dulcemomento/model/Sabor.java src/main/java/mx/dulcemomento/dao/SaborDao.java \
  src/main/java/mx/dulcemomento/web/SaboresServlet.java src/main/webapp/WEB-INF/views/sabores.jsp
feature feature/RF-09-ventas-del-dia "RF-09 y RF-10: captura de ventas del día y total (Refs #9 #10)" \
  src/main/java/mx/dulcemomento/model/LineaVenta.java src/main/java/mx/dulcemomento/dao/VentaDao.java \
  src/main/java/mx/dulcemomento/service/VentaService.java src/main/java/mx/dulcemomento/web/VentasServlet.java \
  src/main/webapp/WEB-INF/views/ventas.jsp src/test/java/mx/dulcemomento/service/VentaServiceTest.java
feature feature/calculos-costos-existencia "Lógica de costos, margen, punto de equilibrio y existencia con pruebas (Refs #15 #16 #18 #21 #23)" \
  src/main/java/mx/dulcemomento/service/CostoService.java src/main/java/mx/dulcemomento/service/ExistenciaService.java \
  src/test/java/mx/dulcemomento/service/CostoServiceTest.java src/test/java/mx/dulcemomento/service/ExistenciaServiceTest.java
feature feature/integracion-continua "Integración continua: GitHub Actions, Travis-CI y Drone" \
  .github .travis.yml .drone.yml
feature feature/documentacion "Documentación, issues del proyecto y scripts de apoyo" docs scripts

git status --short | grep . && { echo "Hay archivos sin agregar (revisa)."; exit 1; } || true
git checkout -q master
git merge -q --no-ff develop -m "Merge branch 'develop' into master: versión beta 1"
git tag -a v0.1.0-beta.1 -m "Primera versión beta: acceso, catálogo y ventas del día"
git checkout -q develop
echo "Listo. Ramas:"; git branch
echo "Siguiente paso: git remote add origin https://github.com/TU-USUARIO/dulce-momento.git"
echo "                git push -u origin master develop --tags   (y las ramas feature/* si quieres: git push origin --all)"
