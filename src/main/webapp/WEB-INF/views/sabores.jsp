<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Dulce Momento</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4" style="max-width:720px">
  <a href="${pageContext.request.contextPath}/inicio">&larr; Inicio</a>
  <h1 class="h4 my-3">Catálogo de sabores</h1>
  <form method="post" action="${pageContext.request.contextPath}/sabores" class="row g-2 mb-4">
    <input type="hidden" name="accion" value="crear">
    <div class="col-12 col-md-6"><input class="form-control" name="nombre" placeholder="Nombre del sabor" maxlength="60" required></div>
    <div class="col-8 col-md-4">
      <select class="form-select" name="tipo">
        <c:forEach var="t" items="${tipos}"><option value="${t}"><c:out value="${t}"/></option></c:forEach>
      </select>
    </div>
    <div class="col-4 col-md-2 d-grid"><button class="btn btn-danger">Agregar</button></div>
  </form>
  <table class="table table-sm align-middle bg-white">
    <thead><tr><th>Sabor</th><th>Tipo</th><th class="text-end">Precio</th><th></th></tr></thead>
    <tbody>
    <c:forEach var="s" items="${sabores}">
      <tr class="${s.activo ? '' : 'text-muted'}">
        <td><c:out value="${s.nombre}"/></td>
        <td><c:out value="${s.tipo}"/></td>
        <td class="text-end"><fmt:formatNumber value="${s.precio}" type="currency"/></td>
        <td class="text-end">
          <form method="post" action="${pageContext.request.contextPath}/sabores" class="d-inline">
            <input type="hidden" name="accion" value="estado"><input type="hidden" name="id" value="${s.id}">
            <input type="hidden" name="activo" value="${s.activo ? 0 : 1}">
            <button class="btn btn-sm btn-outline-secondary">${s.activo ? 'Desactivar' : 'Activar'}</button>
          </form>
        </td>
      </tr>
    </c:forEach>
    </tbody>
  </table>
</div>
</body>
</html>
