<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<main class="main-content">
    <div class="card" style="max-width: 560px; margin: 0 auto;">
        <h1>${titulo}</h1>

        <form action="${pageContext.request.contextPath}/mantenimiento/guardar" method="post">
            <input type="hidden" name="id" value="${pelicula.id}"/>

            <div class="form-group">
                <label for="director">Director</label>
                <input type="text" id="director" name="director" value="${pelicula.director}" class="form-control" required/>
            </div>

            <div class="form-group">
                <label for="titulo">Título</label>
                <input type="text" id="titulo" name="titulo" value="${pelicula.titulo}" class="form-control" required/>
            </div>

            <div class="form-group">
                <label for="fecha">Fecha de estreno</label>
                <!-- Nota: para datetime-local el formato debe ser yyyy-MM-ddTHH:mm -->
                <input type="datetime-local" id="fecha" name="fecha" 
                       value="${pelicula.fecha}" 
                       class="form-control" required/>
            </div>

            <div class="action-buttons">
                <button type="submit" class="btn btn-primary">Guardar</button>
                <a href="${pageContext.request.contextPath}/mantenimiento" class="btn btn-secondary">Cancelar</a>
            </div>
        </form>
    </div>
</main>
<%@ include file="footer.jsp" %>
