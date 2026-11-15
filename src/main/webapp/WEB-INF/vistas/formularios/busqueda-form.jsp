<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html><html lang="es"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Buscar empleados</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css"></head><body><main class="wrap narrow"><a class="back" href="${pageContext.request.contextPath}/controlador/inicio">← Volver</a><section class="panel"><p class="eyebrow">EMPLEADOS</p><h1>Buscar empleados</h1><p>Completa uno o varios campos. Los campos vacíos no se aplicarán como filtro.</p>
<% if (request.getAttribute("mensajeError") != null) { %><div class="alert error"><%= request.getAttribute("mensajeError") %></div><% } %>
<form method="post" action="${pageContext.request.contextPath}/controlador/buscar"><div class="form-grid">
<div><label for="nombre">Nombre</label><input id="nombre" name="nombre" placeholder="Nombre o parte del nombre"></div>
<div><label for="dni">DNI</label><input id="dni" name="dni" maxlength="9" placeholder="DNI o parte del DNI"></div>
<div><label for="sexo">Sexo</label><select id="sexo" name="sexo"><option value="">Cualquiera</option><option value="M">M</option><option value="F">F</option></select></div>
<div><label for="categoria">Categoría (1-10)</label><input id="categoria" name="categoria" type="number" min="1" max="10"></div>
<div><label for="anyos">Años trabajados</label><input id="anyos" name="anyos" type="number" min="0"></div>
</div><button type="submit">Buscar</button><a class="button secondary" href="${pageContext.request.contextPath}/controlador/form-busqueda">Limpiar</a></form></section></main></body></html>