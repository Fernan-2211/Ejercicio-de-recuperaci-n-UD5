<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<main class="main-content">
    <div class="card" style="max-width: 480px; margin: 0 auto;">
        <h1>Error de autenticación</h1>

        <div class="alert alert-error" id="alert-login-error">
            ${error}
        </div>

        <p>El usuario o la contraseña introducidos no son válidos.</p>

        <div class="action-buttons">
            <a href="${pageContext.request.contextPath}/login" class="btn btn-primary" id="btn-retry">
                Volver a intentar
            </a>
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary" id="btn-inicio">
                Inicio
            </a>
        </div>
    </div>
</main>
<%@ include file="footer.jsp" %>
