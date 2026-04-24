package servlets;

import dao.SuscripcionDAO;
import entities.Suscripcion;
import entities.SuscripcionEstandar;
import entities.SuscripcionFamiliar;
import entities.SuscripcionPremium;
import exceptions.PinInvalidoException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;


public class SuscripcionServlet extends HttpServlet {
    private SuscripcionDAO dao = new SuscripcionDAO();


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) {
            accion = "listar";
        }

        try {
            switch (accion) {
                case "eliminar":
                    int idEliminar = Integer.parseInt(request.getParameter("id"));
                    dao.delete(idEliminar);
                    response.sendRedirect("SuscripcionServlet?accion=listar");
                    break;

                case "listar":
                default:
                    List<Suscripcion> lista = dao.getAll();
                    request.setAttribute("listaSuscripciones", lista);
                    request.getRequestDispatcher("listado.jsp").forward(request, response);
                    break;
            }
        } catch (Exception e) {
            System.err.println("Error en el GET del Servlet: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");

        if ("registrar".equals(accion)) {
            try {
                int idUsuario = Integer.parseInt(request.getParameter("idUsuario"));
                int dias = Integer.parseInt(request.getParameter("diasVigencia"));
                String tipoStr = request.getParameter("tipo");

                Suscripcion nueva = null;

                if ("ESTANDAR".equals(tipoStr)) {
                    nueva = new SuscripcionEstandar(idUsuario, dias);
                } else if ("PREMIUM".equals(tipoStr)) {
                    nueva = new SuscripcionPremium(idUsuario, dias);
                } else if ("FAMILIAR".equals(tipoStr)) {
                    int pin = Integer.parseInt(request.getParameter("pin"));
                    nueva = new SuscripcionFamiliar(idUsuario, dias, pin);
                }

                if (nueva != null) {
                    dao.insert(nueva);
                }


                response.sendRedirect("SuscripcionServlet?accion=listar");

            } catch (PinInvalidoException e) {
                request.setAttribute("error", e.getMessage());
                request.getRequestDispatcher("registro.jsp").forward(request, response);

            } catch (NumberFormatException e) {
                request.setAttribute("error", "Por favor, ingrese valores numéricos válidos en los campos correspondientes.");
                request.getRequestDispatcher("registro.jsp").forward(request, response);
            } catch (Exception e) {
                System.err.println("Error en el POST del Servlet: " + e.getMessage());
            }
        }
    }
}