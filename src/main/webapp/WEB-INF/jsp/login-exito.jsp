<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<main class="main-content">
    <div class="card" style="max-width: 560px; margin: 0 auto;">
        <h1>Login correcto</h1>

        <div class="alert alert-success">
            Bienvenido, <strong>${usuario.login}</strong>. Has iniciado sesión correctamente.
        </div>

        <h3>Datos del usuario</h3>
        <dl>
            <dt>Login</dt>
            <dd>${usuario.login}</dd>
            <dt>ID</dt>
            <dd>${usuario.id}</dd>
        </dl>

        <div class="action-buttons">
            <a href="${pageContext.request.contextPath}/mantenimiento" class="btn btn-primary" id="btn-mantenimiento">
                Mantenimiento de películas
            </a>
            <a href="${pageContext.request.contextPath}/registro" class="btn btn-success" id="btn-registrar-admin">
                Registrar nuevo admin
            </a>
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary" id="btn-volver">
                Volver al inicio
            </a>
        </div>
    </div>
</main>
<%@ include file="footer.jsp" %>
