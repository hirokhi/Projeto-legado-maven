package br.gov.detran.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DownloadPdfServlet extends HttpServlet{


     @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        byte[] pdf = (byte[]) request.getSession().getAttribute("pdfGerado");

        if (pdf == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND,
                               "PDF não disponível");
            return;
        }

        response.setContentType("application/pdf");
        response.setHeader(
            "Content-Disposition",
            "attachment; filename=\"relatorio_importacao.pdf\""
        );

        response.setContentLength(pdf.length);

        ServletOutputStream out = response.getOutputStream();
        out.write(pdf);
        out.flush();
        out.close();
    }

    
}
