<%@ page contentType="text/html;charset=UTF-8" %>
<%
    String usuario = (String) session.getAttribute("usuarioLogado");
    String perfil = (String) session.getAttribute("perfilUsuario");
%>

<html>
<body>

<h2>Área Administrativa</h2>

Usuário: <b><%= usuario %></b><br>
Perfil: <b><%= perfil %></b>

<hr>

<p>Funções administrativas aqui.</p>

<a href="logout">Sair</a>

</body>
</html>
