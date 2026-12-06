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
  <a href="${pageContext.request.contextPath}/inicio">&larr; Inicio</a>
  <h1 class="h4 my-3">Ventas del día</h1>
  <c:if test="${not empty ok}"><div class="alert alert-success"><c:out value="${ok}"/></div></c:if>
  <c:if test="${not empty error}"><div class="alert alert-danger"><c:out value="${error}"/></div></c:if>
  <form method="get" action="${pageContext.request.contextPath}/ventas" class="mb-3">
    <input class="form-control" type="date" name="fecha" value="${fecha}" onchange="this.form.submit()">
  </form>
  <form method="post" action="${pageContext.request.contextPath}/ventas">
    <input type="hidden" name="fecha" value="${fecha}">
    <table class="table align-middle bg-white">
      <tbody>
      <c:forEach var="l" items="${lineas}">
        <tr>
          <td><c:out value="${l.sabor}"/></td>
          <td style="width:110px"><input class="form-control form-control-lg text-end" type="number" inputmode="numeric" min="0" max="999" name="s${l.saborId}" value="${l.piezas}"></td>
        </tr>
      </c:forEach>
      </tbody>
      <tfoot>
        <tr class="table-light fw-bold"><td>Total</td><td class="text-end"><c:out value="${totalPiezas}"/> pzas · <fmt:formatNumber value="${totalImporte}" type="currency"/></td></tr>
      </tfoot>
    </table>
    <div class="d-grid"><button class="btn btn-danger btn-lg" type="submit">Guardar ventas</button></div>
  </form>
</div>
</body>
</html>
