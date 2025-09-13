package dao;

import modelo.Cliente;
import utils.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    public List<Cliente> ListarClientes() throws SQLException{
        List<Cliente> clientes = new ArrayList<>();

        String query = "{CALL LISTAR_CLIENTES()}";

        try (Connection conn = Conexion.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                clientes.add(new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                        rs.getString("distrito")
                ));
            }
        }
        return clientes;
    }

    public Cliente obtenerCliente(int id) throws SQLException{
        Cliente cliente = null;

        String query = "{CALL OBTENER_CLIENTE(?)}";

        try (Connection conn = Conexion.getConnection()) {
            CallableStatement stmt = conn.prepareCall(query);

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                cliente = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                        rs.getInt("direccion")
                );
            }
        }
        return cliente;
    }

    public void RegistrarCliente(Cliente cliente) throws SQLException{
        String query = "{CALL REGISTRAR_CLIENTE(?,?,?,?,?)}";

        try (Connection conn = Conexion.getConnection()) {
            CallableStatement stmt = conn.prepareCall(query);

            stmt.setString(1, cliente.getNombre());
            stmt.setString(2, cliente.getApellido());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getTelefono());
            stmt.setInt(5, cliente.getDireccion());

            stmt.executeUpdate();
        }
    }

    public void EliminarCliente(int id) throws SQLException{
        String query = "{CALL ELIMINAR_CLIENTE(?)}";

        try (Connection conn = Conexion.getConnection()) {
            CallableStatement stmt = conn.prepareCall(query);

            stmt.setInt(1, id);

            stmt.executeUpdate();
        }
    }

    public void EditarCliente(Cliente cliente) throws SQLException{
        String query = "{CALL EDITAR_CLIENTE(?,?,?,?,?,?)}";

        try (Connection conn = Conexion.getConnection()) {
            CallableStatement stmt = conn.prepareCall(query);

            stmt.setString(1, cliente.getNombre());
            stmt.setString(2, cliente.getApellido());
            stmt.setString(3, cliente.getEmail());
            stmt.setString(4, cliente.getTelefono());
            stmt.setInt(5, cliente.getDireccion());
            stmt.setInt(6, cliente.getId());

            stmt.executeUpdate();
        }
    }
}
