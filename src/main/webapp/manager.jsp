<%@ page contentType="text/html;charset=UTF-8" %>
<%
    String usuario = (String) session.getAttribute("usuarioLogado");
%>

<html>
<head>
    <title>Home</title>
</head>
<body>

<h2>Bem-vindo,Area de Gerencia <%= usuario %></h2>

<p>Área restrita a gestores do sistema.</p>

<a href="logout">Sair</a>

</body>
</html>
