<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Login</title>
</head>
<body>

<h2>Login</h2>

<form action="login" method="post">
    Usuário: <input type="text" name="usuario"/><br><br>
    Senha: <input type="password" name="senha"/><br><br>
    <input type="submit" value="Entrar"/>
</form>

<% if (request.getAttribute("erro") != null) { %>
    <p style="color:red;"><%= request.getAttribute("erro") %></p>
<% } %>

</body>
</html>
