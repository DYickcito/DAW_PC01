<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.Cliente" %>
<% Cliente cliente = (Cliente) request.getAttribute("cliente"); %>
<html>
<head>
    <title>Editar Cliente</title>
</head>
<body>
    <h1>Editar Cliente</h1>

    <form action="ClienteServlet" method="POST">
        <input type="hidden" name="accion" value="Actualizar">
        <input type="hidden" name="id" value="<%= cliente.getId() %>">

        <label>Nombre</label><br>
        <input type="text" name="nombre" value="<%= cliente.getNombre() %>" required><br><br>
        <label>Apellido</label><br>
        <input type="text" name="apellido" value="<%= cliente.getApellido() %>" required><br><br>
        <label>Email</label><br>
        <input type="text" name="email" value="<%= cliente.getEmail() %>" required><br><br>
        <label>Telefono</label><br>
        <input type="text" name="telefono" value="<%= cliente.getTelefono() %>" minlength="9" maxlength="9" min="900000000" max="999999999" required><br><br>
        <label>Direccion</label><br>
        <input type="text" name="direccion" value="<%= cliente.getDireccion() %>" required><br><br>

        <button type="submit">Actualizar</button>
    </form>

    <br>

    <a href="ClienteServlet">Cancelar</a>
</body>
</html>
