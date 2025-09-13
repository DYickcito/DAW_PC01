<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Cliente" %>
<%@ page import="modelo.Distrito" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Listado de Clientes</title>
</head>
<body>
    <h1>Clientes</h1>

    <a href="ClienteServlet?accion=Crear">Nuevo Cliente</a>
    <form action="ClienteServlet" method="GET">
        <label for="distrito">Filtrar por distrito:</label>
        <select name="id" id="distrito">
            <option value="">Todos</option>
            <%
                List<Distrito> distritos = (List<Distrito>) request.getAttribute("distritos");
                Integer idDistritoSel = (Integer) request.getAttribute("idDistritoSeleccionado");

                if (distritos != null) {
                    for (Distrito d : distritos) {
                        String selected = (idDistritoSel != null && idDistritoSel == d.getId()) ? "selected" : "";
            %>
            <option value="<%= d.getId() %>" <%= selected %>><%= d.getDistrito() %></option>
            <%
                    }
                }
            %>
        </select>
        <button type="submit" name="accion" value="Filtrar">Filtrar</button>
    </form>
    <table border="1">
        <tr>
            <th>Nombre</th>
            <th>Apelido</th>
            <th>Email</th>
            <th>Telefono</th>
            <th>Distrito</th>
            <th>Acciones</th>
        </tr>

        <%
            List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
            if (clientes != null && !clientes.isEmpty()) {
                for (Cliente cliente : clientes) {
        %>

        <tr>
            <td><%= cliente.getNombre() %></td>
            <td><%= cliente.getApellido() %></td>
            <td><%= cliente.getEmail() %></td>
            <td><%= cliente.getTelefono() %></td>
            <td><%= cliente.getDistrito() %></td>
            <td>
                <a href="ClienteServlet?accion=Editar&id=<%= cliente.getId() %>">Editar</a>

                <form action="ClienteServlet" method="POST" style="display:inline;">
                    <input type="hidden" name="accion" value="Eliminar">
                    <input type="hidden" name="id" value="<%= cliente.getId() %>">
                    <button type="submit">Eliminar</button>
                </form>
            </td>
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="6">No hay Clientes registrados</td>
        </tr>

        <%
            }
        %>
    </table>
</body>
</html>