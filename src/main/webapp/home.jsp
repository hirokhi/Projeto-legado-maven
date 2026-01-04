<%@ page contentType="text/html;charset=UTF-8" %>
<%
    String usuario = (String) session.getAttribute("usuarioLogado");
%>

<html>
<head>
    <title>Home</title>
</head>
<body>

<h2>Bem-vindo, <%= usuario %></h2>

<p>Área restrita do sistema.(HOME)</p>


<a href="importar-arquivo">Importar Arquivo</a>

<a href="logout">Sair</a>

</body>
</html>
