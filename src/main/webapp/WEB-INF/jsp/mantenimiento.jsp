<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<main class="main-content">
    <div class="card">
        <h1>Mantenimiento de películas</h1>

        <c:if test="${not empty exito}">
            <div class="alert alert-success">${exito}</div>
        </c:if>

        <div style="margin-bottom: 20px;">
            <a href="${pageContext.request.contextPath}/mantenimiento/nueva" class="btn btn-success">
                Alta nueva película
            </a>
        </div>

        <c:if test="${not empty peliculas}">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Director</th>
                        <th>Título</th>
                        <th>Fecha</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${peliculas}" var="pelicula">
                        <tr>
                            <td>${pelicula.id}</td>
                            <td>${pelicula.director}</td>
                            <td>${pelicula.titulo}</td>
                            <td>${pelicula.fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/mantenimiento/editar/${pelicula.id}"
                                   class="btn btn-secondary btn-sm">Editar</a>
                                <a href="${pageContext.request.contextPath}/mantenimiento/eliminar/${pelicula.id}"
                                   class="btn btn-danger btn-sm"
                                   onclick="return confirm('¿Seguro?');">Eliminar</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>

        <div class="action-buttons">
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger">Cerrar sesión</a>
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">Inicio</a>
        </div>
    </div>
</main>
<%@ include file="footer.jsp" %>
