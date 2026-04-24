<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="entities.Suscripcion" %>
<%@ page import="entities.SuscripcionFamiliar" %>

<%
    List<Suscripcion> lista = (List<Suscripcion>) request.getAttribute("listaSuscripciones");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Suscripciones Guardadas</title>
    <style>
        body {
            font-family: system-ui, -apple-system, sans-serif;
            padding: 30px;
            background-color: #f4f4f9;
            color: #333;
        }
        .container { max-width: 1000px; margin: auto; }
        h1 { color: #2c3e50; border-bottom: 2px solid #0056b3; padding-bottom: 10px; }

        /* Botones */
        .nav-actions { margin-bottom: 25px; }
        .btn {
            display: inline-block;
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 4px;
            font-weight: bold;
            transition: background 0.3s;
        }
        .btn-menu { background-color: #6c757d; color: white; }
        .btn-menu:hover { background-color: #5a6268; }
        .btn-add { background-color: #28a745; color: white; margin-left: 10px; }
        .btn-add:hover { background-color: #218838; }
        .btn-danger { background-color: #dc3545; color: white; padding: 5px 10px; font-size: 14px; }
        .btn-danger:hover { background-color: #c82333; }

        /* Tabla */
        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        th, td { padding: 15px; border: 1px solid #eee; text-align: left; }
        th { background-color: #0056b3; color: white; text-transform: uppercase; font-size: 14px; }
        tr:hover { background-color: #f8f9fa; }

        .badge {
            padding: 4px 8px;
            border-radius: 12px;
            font-size: 12px;
            font-weight: bold;
            background-color: #e9ecef;
        }
    </style>
</head>
<body>

    <div class="container">
        <h1>Suscripciones en el Sistema</h1>

        <div class="nav-actions">
            <a href="index.jsp" class="btn btn-menu">← Volver al Menú</a>
            <a href="registro.jsp" class="btn btn-add">+ Nueva Suscripción</a>
        </div>

        <% if (lista != null && !lista.isEmpty()) { %>
            <table>
                <thead>
                    <tr>
                        <th>Código</th>
                        <th>ID Usuario</th>
                        <th>Tipo de Plan</th>
                        <th>Vigencia</th>
                        <th>Detalles</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Suscripcion s : lista) { %>
                        <tr>
                            <td><strong>#<%= s.getCodigoSuscripcion() %></strong></td>
                            <td><%= s.getIdUsuario() %></td>
                            <td><span class="badge"><%= s.getTipoSuscripcion() %></span></td>
                            <td><%= s.getDiasVigencia() %> días</td>
                            <td>
                                <% if (s instanceof SuscripcionFamiliar) { %>
                                    <small style="color: #28a745;">✔ Protección Parental</small>
                                <% } else { %>
                                    <small style="color: #999;">Plan Individual</small>
                                <% } %>
                            </td>
                            <td>
                                <a href="SuscripcionServlet?accion=eliminar&id=<%= s.getCodigoSuscripcion() %>"
                                   class="btn btn-danger"
                                   onclick="return confirm('¿Eliminar suscripción #<%= s.getCodigoSuscripcion() %>?');">
                                   Eliminar
                                </a>
                            </td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        <% } else { %>
            <div style="background: white; padding: 40px; text-align: center; border-radius: 8px; border: 1px dashed #ccc;">
                <p style="color: #666; font-size: 18px;">No se encontraron suscripciones guardadas.</p>
                <a href="registro.jsp" style="color: #0056b3;">Comienza registrando la primera aquí.</a>
            </div>
        <% } %>
    </div>

</body>
</html>