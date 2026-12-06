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
<div class="container py-4" style="max-width:520px">
  <div class="d-flex justify-content-between align-items-center mb-4">
    <h1 class="h4 mb-0">Hola, <c:out value="${sessionScope.usuario.nombre}"/></h1>
    <form method="post" action="${pageContext.request.contextPath}/logout"><button class="btn btn-outline-secondary btn-sm">Salir</button></form>
  </div>
  <div class="d-grid gap-3">
    <a class="btn btn-danger btn-lg" href="${pageContext.request.contextPath}/ventas">Registrar ventas de hoy</a>
    <c:if test="${sessionScope.usuario.rol == 'ADMIN'}">
      <a class="btn btn-outline-danger btn-lg" href="${pageContext.request.contextPath}/sabores">Catálogo de sabores</a>
    </c:if>
  </div>
</div>
</body>
</html>
