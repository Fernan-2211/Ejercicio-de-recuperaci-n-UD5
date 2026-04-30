<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<main class="main-content">
    <div class="card">
        <h1>Información de la aplicación</h1>

        <div class="info-section">
            <h3>Descripción</h3>
            <p>
                <strong>Filmografía</strong> es una aplicación web desarrollada con
                <strong>Spring Boot</strong>, <strong>Spring Data JPA</strong> y el patrón
                <strong>MVC</strong>.
            </p>
        </div>

        <div class="info-section">
            <h3>Tecnologías utilizadas</h3>
            <ul>
                <li>Spring Boot 2.7.18</li>
                <li>Spring Data JPA</li>
                <li>JSP / JSTL (Vistas)</li>
                <li>H2 Database / MySQL</li>
                <li>Maven</li>
                <li>Java 11+</li>
            </ul>
        </div>

        <div class="info-section">
            <h3>Autor</h3>
            <p>Fernando Rodriguez Caro</p>
        </div>

        <div class="info-section">
            <h3>Versión</h3>
            <p>1.0.0</p>
        </div>

        <div class="action-buttons">
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary" id="btn-volver-inicio">Volver al inicio</a>
        </div>
    </div>
</main>
<%@ include file="footer.jsp" %>
