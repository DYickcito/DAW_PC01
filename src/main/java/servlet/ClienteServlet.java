package servlet;

import dao.DistritoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;

import dao.ClienteDAO;
import modelo.Cliente;
import modelo.Distrito;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/ClienteServlet")
public class ClienteServlet extends HttpServlet {
    private ClienteDAO clienteDAO;
    private DistritoDAO distritoDAO;

    @Override
    public void init() {
        clienteDAO = new ClienteDAO();
        distritoDAO = new DistritoDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion =  request.getParameter("accion");
        if (accion == null) accion = "Listar";

        try {
            switch (accion) {
                case "Crear":
                    formCrearCliente(request, response);
                    break;
                case "Editar":
                    formEditarCliente(request, response);
                    break;
                case "Filtrar":
                    listarClientesDistrito(request, response);
                    break;
                default:
                    listarClientes(request, response);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String accion =  request.getParameter("accion");

        try {
            switch (accion) {
                case "Registrar":
                    registrarCliente(request, response);
                    break;
                case "Actualizar":
                    editarCliente(request, response);
                    break;
                case "Eliminar":
                    eliminarCliente(request, response);
                    break;
                default:
                    response.sendRedirect("CienteServlet");
                    break;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void listarClientes (HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Cliente> lista = clienteDAO.ListarClientes();
            List<Distrito> listaDistritos = distritoDAO.listarDistritos();

            request.setAttribute("clientes", lista);
            request.setAttribute("distritos", listaDistritos);
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void listarClientesDistrito (HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            List<Cliente> listaClientesDistrito = distritoDAO.listarClientesDistrito(id);
            List<Distrito> listaDistritos = distritoDAO.listarDistritos();

            request.setAttribute("clientes", listaClientesDistrito);
            request.setAttribute("distritos", listaDistritos);
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void formCrearCliente(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Distrito> listaDistritos= distritoDAO.listarDistritos();
            request.setAttribute("distritos", listaDistritos);
            request.getRequestDispatcher("/formCrearCliente.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void formEditarCliente(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Cliente cliente = clienteDAO.obtenerCliente(id);
            request.setAttribute("cliente", cliente);
            request.getRequestDispatcher("/formEditarCliente.jsp").forward(request, response);
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void registrarCliente(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String email = request.getParameter("email");
        String telefono = request.getParameter("telefono");
        int direccion = Integer.parseInt(request.getParameter("direccion"));

        try {
            Cliente cliente = new Cliente(nombre, apellido, email, telefono, direccion);
            clienteDAO.RegistrarCliente(cliente);
            response.sendRedirect("ClienteServlet");
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void editarCliente(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String email = request.getParameter("email");
        String telefono = request.getParameter("telefono");
        int direccion = Integer.parseInt(request.getParameter("direccion"));

        try {
            Cliente cliente = new Cliente(id, nombre, apellido, email, telefono, direccion);
            clienteDAO.EditarCliente(cliente);
            response.sendRedirect("ClienteServlet");
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void eliminarCliente(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        try {
            clienteDAO.EliminarCliente(id);
            response.sendRedirect("ClienteServlet");
        }  catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }
}
