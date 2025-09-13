<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.Distrito" %>
<%@ page import="java.util.List" %>
<html>
<head>
    <meta charset="utf-8">
    <title>Registrar Cliente</title>
</head>
<body>
<h1>Registrar Cliente</h1>

<form action="ClienteServlet" method="POST" >
    <input type="hidden" name="accion" Value="Registrar">

    <label>Nombre</label><br>
    <input type="text" name="nombre" placeholder="Nombre" required><br><br>
    <label>Apellido</label><br>
    <input type="text" name="apellido" placeholder="Apellido" required><br><br>
    <label>Email</label><br>
    <input type="email" name="email" placeholder="usuario@gmail.com" required><br><br>
    <label>Telefono</label><br>
    <input type="number" name="telefono" placeholder="900000000" maxlength="9" minlength="9" step="1" min="900000000" max="999999999" required><br><br>
    <label>Distrito</label><br>
    <select name="distrito">
        <option value="">Selecione</option>
        <%
            List<Distrito> distritos = (List<Distrito>) request.getAttribute("distritos");
            if (distritos != null && !distritos.isEmpty()) {
                for (Distrito distrito : distritos) {
        %>

        <option value="<%= distrito.getId() %>"><%= distrito.getDistrito() %></option>

        <%
                }
            }
        %>
    </select>

    <button type="submit">Registrar</button>
</form>

<br>

<a href="ClienteServlet">Cancelar</a>

</body>
</html>