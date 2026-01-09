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

<p>Área restrita do sistema.</p>


    <h2>Importar Arquivo</h2>




    <form action="importar-arquivo" method="post" enctype="multipart/form-data">
    <input type="file" name="arquivo" accept=".txt" />
    <br/><br/>
    <input type="radio" name="tipo-arquivo" value="pdf" checked> PDF<br>
    <input type="radio" name="tipo-arquivo" value="excel"> Excel<br>

    <input type="submit" value="Enviar" />
    </form>



<% if (request.getAttribute("mensagem") != null) { %>
    <p><b><%= request.getAttribute("mensagem") %></b></p>
<% } %>

<% if (request.getAttribute("conteudo") != null) { %>
    <h3>Conteúdo do arquivo:</h3>
    <pre><%= request.getAttribute("conteudo") %></pre>
<% } %>

<% String msg = (String) request.getAttribute("mensagemRetorno");
if(msg != null ){
%>
<b><%= msg %></b>
    <form action="downloadPdf" method="get">
        <button type="submit">Baixar PDF</button>
    </form>

<% 
}
%>

<a href="home">Sair</a>

</body>
</html>
