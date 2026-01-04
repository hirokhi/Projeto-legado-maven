package br.gov.detran.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import br.gov.detran.model.Usuario;
import br.gov.detran.repository.UsuarioRepository;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

         String login = request.getParameter("usuario");
         String senha = request.getParameter("senha");

    Usuario usuario = UsuarioRepository.autenticar(login, senha);

    if (usuario != null) {

        HttpSession session = request.getSession(true);
        session.setAttribute("usuarioLogado", usuario.getLogin());
        session.setAttribute("perfilUsuario", usuario.getPerfil());

        // Redirecionamento por perfil
        if ("ADMIN".equals(usuario.getPerfil())) {
            response.sendRedirect("admin.jsp");
        } else if ("MANAGER".equals(usuario.getPerfil())) {
            response.sendRedirect("manager.jsp");
        } else {
            response.sendRedirect("home.jsp");
        }

    } else {
        request.setAttribute("erro", "Usuário ou senha inválidos");
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
    }
}
