package br.gov.detran.servlet;
import java.io.ByteArrayOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import br.gov.detran.util.PdfUtil;

public class ImportarServlet extends HttpServlet {



     @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Encaminha para a JSP de importação
        request.getRequestDispatcher("importar-arquivo.jsp")
               .forward(request, response);
    }


     protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String tipo_arquivo = request.getParameter("tipo-arquivo");

                
         if (!ServletFileUpload.isMultipartContent(request)) {
            request.setAttribute("mensagem", "Requisição inválida.");
            request.getRequestDispatcher("importar-arquivo.jsp").forward(request, response);
            return;
        }
        StringBuilder conteudoArquivo = new StringBuilder();
        StringBuffer conteudo = new StringBuffer();
        try {
            DiskFileItemFactory factory = new DiskFileItemFactory();
            ServletFileUpload upload = new ServletFileUpload(factory);

            List<FileItem> itens = upload.parseRequest(request);

            for (FileItem item : itens) {
                if (!item.isFormField()) {

                    File arquivoTemp = File.createTempFile("upload_", ".txt");
                    item.write(arquivoTemp);

                    BufferedReader reader =
                            new BufferedReader(new FileReader(arquivoTemp));

                    String linha;
                    while ((linha = reader.readLine()) != null) {
                        conteudoArquivo.append(linha).append("\n");
                        conteudo.append(linha).append("\n");
                    }
                    reader.close();
                    arquivoTemp.delete();
                }
            }



            //PdfUtil.gerarPdf(conteudo);

            
            if("pdf".equals(tipo_arquivo)){
            byte[] pdf = PdfUtil.gerarPdfMemoria(conteudo);
            request.getSession().setAttribute("pdfGerado", pdf);
                request.setAttribute("mensagemRetorno", "Arquivo importado com sucesso.PDF");
            }else{
                
                request.setAttribute("mensagemRetorno", "Arquivo importado com sucesso.EXCEL");    
            }
            request.setAttribute("conteudo", conteudoArquivo.toString());

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("mensagem", "Erro ao importar arquivo.");
        }


        request.getRequestDispatcher("importar-arquivo.jsp")
               .forward(request, response);
    }
    
}
