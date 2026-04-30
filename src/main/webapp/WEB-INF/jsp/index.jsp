<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<main class="main-content">
    <div class="card">
        <h1>Filmografía</h1>
        <p>
            Consulta la filmografía de tus directores de cine favoritos.
            Explora películas, gestiona el catálogo y descubre nuevas obras maestras.
        </p>
        <div class="action-buttons">
            <a href="${pageContext.request.contextPath}/info" class="btn btn-secondary" id="btn-info">
                Info
            </a>
            <a href="${pageContext.request.contextPath}/consultar" class="btn btn-primary" id="btn-consultar">
                Consultar directores
            </a>
            <a href="${pageContext.request.contextPath}/login" class="btn btn-outline" id="btn-login">
                Login
            </a>
        </div>
    </div>
</main>
<%@ include file="footer.jsp" %>
