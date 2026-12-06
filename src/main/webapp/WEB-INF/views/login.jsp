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
<div class="container py-5" style="max-width:420px">
  <h1 class="h3 text-center mb-4">Dulce Momento</h1>
  <c:if test="${not empty error}"><div class="alert alert-danger"><c:out value="${error}"/></div></c:if>
  <form method="post" action="${pageContext.request.contextPath}/login" class="card card-body shadow-sm">
    <label class="form-label" for="usuario">Usuario</label>
    <input class="form-control form-control-lg mb-3" id="usuario" name="usuario" autocomplete="username" required maxlength="40">
    <label class="form-label" for="contrasena">Contraseña</label>
    <input class="form-control form-control-lg mb-3" id="contrasena" name="contrasena" type="password" autocomplete="current-password" required>
    <button class="btn btn-danger btn-lg" type="submit">Entrar</button>
  </form>
</div>
</body>
</html>
