<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Sistema de Suscripciones</title>
    <style>
        body {
            font-family: system-ui, -apple-system, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            background-color: #f4f4f9;
            margin: 0;
        }
        .menu-container {
            background: white;
            padding: 40px;
            border-radius: 8px;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
            text-align: center;
        }
        h1 { color: #2c3e50; margin-bottom: 30px; }
        .btn {
            display: inline-block;
            padding: 15px 25px;
            margin: 10px;
            background-color: #0056b3;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            font-size: 16px;
            font-weight: bold;
        }
        .btn-success { background-color: #28a745; }
        .btn:hover { opacity: 0.9; }
    </style>
</head>
<body>
    <div class="menu-container">
        <h1>Sistema de Gestión de Suscripciones</h1>

        <a href="SuscripcionServlet?accion=listar" class="btn">Mirar Suscripciones Guardadas</a>

        <a href="registro.jsp" class="btn btn-success">Registrar Nueva Suscripción</a>
    </div>
</body>
</html>