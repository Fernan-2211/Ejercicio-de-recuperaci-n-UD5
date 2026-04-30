<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<main class="main-content">
    <div class="card">
        <h1>Directores consultados</h1>

        <c:if test="${empty directores}">
            <div class="alert alert-info">
                No se ha consultado ningún director en esta sesión.
            </div>
        </c:if>

        <c:if test="${not empty directores}">
            <p>Has consultado <strong>${directores.size()}</strong> director(es):</p>
            <ul class="director-list" id="lista-directores">
                <c:forEach items="${directores}" var="dir">
                    <li>${dir}</li>
                </c:forEach>
            </ul>
        </c:if>

        <div class="action-buttons">
            <a href="${pageContext.request.contextPath}/nueva-sesion" class="btn btn-primary" id="btn-nueva-sesion">
                Nueva sesión de consultas
            </a>
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary" id="btn-inicio">
                Inicio
            </a>
        </div>
    </div>
</main>
<%@ include file="footer.jsp" %>
