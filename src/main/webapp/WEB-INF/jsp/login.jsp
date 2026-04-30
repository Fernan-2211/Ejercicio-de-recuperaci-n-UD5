<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<main class="main-content">
    <div class="card" style="max-width: 480px; margin: 0 auto;">
        <h1>Acceso de administrador</h1>

        <c:if test="${not empty error}">
            <div class="alert alert-error" id="alert-error-login">
                ${error}
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/autenticar" method="post" id="form-login">
            <div class="form-group">
                <label for="login">Usuario</label>
                <input type="text" id="login" name="login" class="form-control"
                       placeholder="Introduce tu usuario" required autofocus/>
            </div>
            <div class="form-group">
                <label for="clave">Contraseña</label>
                <input type="password" id="clave" name="clave" class="form-control"
                       placeholder="Introduce tu contraseña" required/>
            </div>
            <div class="action-buttons">
                <button type="submit" class="btn btn-primary" id="btn-entrar">
                    Entrar
                </button>
                <a href="${pageContext.request.contextPath}/" class="btn btn-secondary" id="btn-volver">
                    Volver
                </a>
            </div>
        </form>
    </div>
</main>
<%@ include file="footer.jsp" %>
