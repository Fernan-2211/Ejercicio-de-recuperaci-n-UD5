<%@ page import="java.time.format.DateTimeFormatter" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<main class="main-content">
    <div class="card">
        <h1>Películas de ${director}</h1>

        <p>Se encontraron <strong>${peliculas.size()}</strong> película(s).</p>

        <ul class="movie-list" id="lista-peliculas">
            <c:forEach items="${peliculas}" var="pelicula">
                <li>
                    <span class="movie-title">${pelicula.titulo}</span>
                    <span class="movie-date">
                        ${pelicula.fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}
                    </span>
                </li>
            </c:forEach>
        </ul>

        <div class="action-buttons">
            <a href="${pageContext.request.contextPath}/consultar" class="btn btn-primary" id="btn-otra-consulta">
                Realizar otra consulta
            </a>
            <a href="${pageContext.request.contextPath}/finalizar" class="btn btn-danger" id="btn-finalizar">
                Finalizar
            </a>
        </div>
    </div>
</main>
<%@ include file="footer.jsp" %>
