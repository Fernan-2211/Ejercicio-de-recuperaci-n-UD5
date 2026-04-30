<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<main class="main-content">
    <div class="card" style="max-width: 480px; margin: 0 auto;">
        <h1>Registrar nuevo administrador</h1>

        <c:if test="${not empty registroExito}">
            <div class="alert alert-success">
                ${registroExito}
            </div>
        </c:if>
        <c:if test="${not empty registroError}">
            <div class="alert alert-error">
                ${registroError}
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/registro" method="post" id="form-registro">
            <div class="form-group">
                <label for="login-nuevo">Usuario</label>
                <input type="text" id="login-nuevo" name="login" class="form-control" required autofocus/>
            </div>
            <div class="form-group">
                <label for="clave-nueva">Contraseña</label>
                <input type="password" id="clave-nueva" name="clave" class="form-control" required/>
            </div>
            <div class="action-buttons">
                <button type="submit" class="btn btn-success" id="btn-registrar">
                    Registrar
                </button>
                <a href="${pageContext.request.contextPath}/mantenimiento" class="btn btn-secondary" id="btn-volver">
                    Volver a mantenimiento
                </a>
            </div>
        </form>
    </div>
</main>
<%@ include file="footer.jsp" %>
