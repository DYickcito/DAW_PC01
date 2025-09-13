package dao;

import modelo.Cliente;
import modelo.Distrito;
import utils.Conexion;

import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DistritoDAO {
    public List<Distrito> listarDistritos() throws SQLException {
        List<Distrito> distritos = new ArrayList<>();

        String query = "{CALL LISTAR_DISTRITOS()}";

        try (Connection conn = Conexion.getConnection()){
            CallableStatement stmt = conn.prepareCall(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                distritos.add(new Distrito(
                        rs.getInt("id"),
                        rs.getString("distrito")
                ));
            }
        }
        return distritos;
    }

    public List<Cliente> listarClientesDistrito(int id) throws SQLException {
        List<Cliente> clientesDistrito = new ArrayList<>();

        String query = "{CALL LISTAR_CLIENTES_DISTRITO(?)}";

        try (Connection conn = Conexion.getConnection()) {
            CallableStatement stmt = conn.prepareCall(query);
            stmt.setInt(1, id);


            try(ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    clientesDistrito.add(new Cliente(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("email"),
                            rs.getString("telefono"),
                            rs.getString("distrito")
                    ));
                }
            }
        }
        return clientesDistrito;
    }
}
