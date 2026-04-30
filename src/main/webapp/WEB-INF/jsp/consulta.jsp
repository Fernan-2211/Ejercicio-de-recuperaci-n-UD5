<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<main class="main-content">
    <div class="card">
        <h1>Consultar directores</h1>
        <p>Introduce el nombre de un director de cine para consultar su filmografía.</p>

        <c:if test="${not empty error}">
            <div class="alert alert-error" id="alert-error">
                ${error}
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/buscar" method="post" id="form-consulta">
            <div class="form-group">
                <label for="director">Nombre del director</label>
                <input type="text" id="director" name="director" class="form-control"
                       placeholder="Ej: Steven Spielberg..." required autofocus/>
            </div>
            <div class="action-buttons">
                <button type="submit" class="btn btn-primary" id="btn-consultar">
                    Consultar
                </button>
                <a href="${pageContext.request.contextPath}/" class="btn btn-secondary" id="btn-volver">
                    Volver al inicio
                </a>
            </div>
        </form>
    </div>
</main>
<%@ include file="footer.jsp" %>
