<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html><html lang="es"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Gestión de empleados | Empresa</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css"></head>
<body><header class="hero"><div class="wrap"><p class="eyebrow">PORTAL DE GESTIÓN</p><h1>Empresa</h1><p>Consulta y gestión de empleados y nóminas.</p></div></header>
<main class="wrap"><section class="panel"><h2>Menú principal</h2><p>Selecciona la operación que deseas realizar.</p>
<nav class="menu">
<a class="menu-card" href="${pageContext.request.contextPath}/controlador/empleados"><span class="number">01</span><span><strong>Mostrar empleados</strong><small>Listado de empleados ordenado por nombre.</small></span><b>→</b></a>
<a class="menu-card" href="${pageContext.request.contextPath}/controlador/form-salario"><span class="number">02</span><span><strong>Consultar salario</strong><small>Consulta el salario a partir del DNI.</small></span><b>→</b></a>
<a class="menu-card" href="${pageContext.request.contextPath}/controlador/form-busqueda"><span class="number">03</span><span><strong>Buscar empleados</strong><small>Filtra por nombre, DNI, sexo, categoría o antigüedad.</small></span><b>→</b></a>
</nav></section><footer>Aplicación académica · Gestión de nóminas</footer></main></body></html>