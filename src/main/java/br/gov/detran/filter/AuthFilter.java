package br.gov.detran.filter;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class AuthFilter implements Filter {

   public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
        throws IOException, ServletException {

    HttpServletRequest request = (HttpServletRequest) req;
    HttpServletResponse response = (HttpServletResponse) res;

    HttpSession session = request.getSession(false);

    String uri = request.getRequestURI();

    boolean logado = (session != null && session.getAttribute("usuarioLogado") != null);
    String perfil = logado ? (String) session.getAttribute("perfilUsuario") : null;

    boolean paginaLogin = uri.endsWith("login.jsp") || uri.endsWith("/login");
    boolean paginaLogout = uri.endsWith("/logout");

    // ADMIN só entra em admin.jsp
    if (uri.endsWith("admin.jsp")) {
        if (logado && "ADMIN".equals(perfil)) {
            chain.doFilter(req, res);
        } else {
            response.sendRedirect("login.jsp");
        }
        return;
    }

    // USUÁRIO comum
    if (paginaLogin || paginaLogout || logado) {
        chain.doFilter(req, res);
    } else {
        response.sendRedirect("login.jsp");
    }
}


    public void init(FilterConfig filterConfig) {}
    public void destroy() {}
}
