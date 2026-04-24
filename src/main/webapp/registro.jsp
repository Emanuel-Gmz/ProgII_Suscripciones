<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registrar Suscripción</title>
    <style>
        body { font-family: system-ui, -apple-system, sans-serif; padding: 20px; color: #333; background-color: #f4f4f9; }
        .form-container { max-width: 450px; background: #fff; padding: 25px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); margin: auto; }
        .form-group { margin-bottom: 18px; }
        label { display: block; font-weight: bold; margin-bottom: 6px; color: #495057; }
        input[type="number"], select { width: 100%; padding: 10px; border: 1px solid #ced4da; border-radius: 4px; box-sizing: border-box; font-size: 16px; }
        input[type="number"]:focus, select:focus { border-color: #80bdff; outline: 0; box-shadow: 0 0 0 0.2rem rgba(0,123,255,.25); }
        .btn { padding: 10px 15px; background-color: #28a745; color: #fff; border: none; border-radius: 4px; font-weight: bold; cursor: pointer; font-size: 16px; }
        .btn:hover { background-color: #218838; }
        .btn-cancel { background-color: #6c757d; color: #fff; text-decoration: none; display: inline-block; padding: 10px 15px; border-radius: 4px; margin-left: 10px; font-size: 16px; font-weight: bold;}
        .btn-cancel:hover { background-color: #5a6268; }
        .error-msg { background-color: #f8d7da; color: #721c24; padding: 12px; border-radius: 4px; margin-bottom: 20px; border: 1px solid #f5c6cb; font-weight: 500;}
    </style>
    <script>
        function verificarTipoPlan() {
            const selectTipo = document.getElementById("tipo");
            const grupoPin = document.getElementById("grupoPin");
            const inputPin = document.getElementById("pin");

            if (selectTipo.value === "FAMILIAR") {
                grupoPin.style.display = "block";
                inputPin.setAttribute("required", "true");
            } else {
                grupoPin.style.display = "none";
                inputPin.removeAttribute("required");
                inputPin.value = "";
            }
        }
    </script>
</head>
<body onload="verificarTipoPlan()">

    <div class="form-container">
        <h2>Nueva Suscripción</h2>


        <% if (request.getAttribute("error") != null) { %>
            <div class="error-msg" role="alert">
                <strong>Atención:</strong> <%= request.getAttribute("error") %>
            </div>
        <% } %>


        <form action="SuscripcionServlet" method="post">
            <input type="hidden" name="accion" value="registrar">

            <div class="form-group">
                <label for="idUsuario">ID de Usuario:</label>
                <input type="number" id="idUsuario" name="idUsuario" required min="1" placeholder="Ej: 101">
            </div>

            <div class="form-group">
                <label for="diasVigencia">Días de Vigencia:</label>
                <input type="number" id="diasVigencia" name="diasVigencia" required min="1" placeholder="Ej: 30">
            </div>

            <div class="form-group">
                <label for="tipo">Tipo de Plan:</label>
                <select id="tipo" name="tipo" onchange="verificarTipoPlan()" required>
                    <option value="ESTANDAR">Estándar</option>
                    <option value="PREMIUM">Premium</option>
                    <option value="FAMILIAR">Familiar</option>
                </select>
            </div>


            <div class="form-group" id="grupoPin" style="display: none;">
                <label for="pin">PIN de Acceso Parental (Exactamente 4 cifras):</label>
                <input type="number" id="pin" name="pin" min="1000" max="9999" placeholder="Ej: 1234">
            </div>

            <div style="margin-top: 25px;">
                <button type="submit" class="btn">Guardar Suscripción</button>
                <a href="SuscripcionServlet?accion=listar" class="btn-cancel">Cancelar</a>
            </div>
        </form>
    </div>

</body>
</html>