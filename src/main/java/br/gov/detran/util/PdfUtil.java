package br.gov.detran.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Color;

import com.lowagie.text.Cell;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfCell;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfTable;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.pdf.draw.LineSeparator;
import java.io.ByteArrayOutputStream;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

public class PdfUtil {

    // ====== PDF EM DISCO (legado clássico) ======
    public static File gerarPdf(StringBuffer conteudo) throws Exception {

        File pdf = new File("D:/Estudo/Maven/Projeto_1/temp/arquivo_importado.pdf");

        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(pdf));

        document.open();
        document.add(new Paragraph("RELATÓRIO DE IMPORTAÇÃO"));
        document.add(new Paragraph(" "));
        document.add(new Paragraph(conteudo.toString()));
        document.close();

        return pdf;
    }

    // ====== PDF EM MEMÓRIA (download no navegador) ======
    public static byte[] gerarPdfMemoria(StringBuffer conteudo) throws Exception {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        Document document = new Document(PageSize.A4);
        PdfWriter writer =  PdfWriter.getInstance(document, baos);


        writer.setPageEvent(new RodapePaginacao());
        document.open();

        // adicionando logo

        Image logo = Image.getInstance(PdfUtil.class.getResource("/logo-detran.png"));
        logo.scaleToFit(80, 80);
        logo.setAlignment(Image.LEFT);



        // configurando cabecalho

        Font fonteTitulo = new Font(Font.HELVETICA,14,Font.BOLD);
        Font fonteSub = new Font(Font.HELVETICA,10);

        Paragraph titulo = new Paragraph("DETRAN-DF\nDepartamento de Trânsito do Distrito Federal\nBrasília - DF",fonteTitulo);
        titulo.setAlignment(Element.ALIGN_LEFT);
        

        PdfPTable cabecalho = new PdfPTable(2);
        cabecalho.setWidthPercentage(100);
        cabecalho.setWidths(new int[]{1, 4});
        //cabecalho.set

        PdfPCell cellLogo = new PdfPCell(logo);
        cellLogo.setBorder(Rectangle.NO_BORDER);

        PdfPCell cellTexto = new PdfPCell();
        cellTexto.addElement(titulo);
        cellTexto.setBorder(Rectangle.NO_BORDER);
       // cellTexto.setBackgroundColor(Color);

        cabecalho.addCell(cellLogo);
        cabecalho.addCell(cellTexto);

        document.add(cabecalho);

        //linha que separa


        document.add(new Paragraph(" "));
        LineSeparator line = new LineSeparator();
        document.add(line);
        document.add(new Paragraph(" "));
        
        // dados

        PdfPTable tabela = new PdfPTable(3);
        tabela.setWidthPercentage(100);
        tabela.setWidths(new int[]{2,2,2});

        Font fonteHeader = new Font(Font.HELVETICA,10,Font.BOLD);
        Font fonteBody = new Font(Font.HELVETICA,10);

        //cabecalho da tabela de dados

        tabela.addCell(criarCelula("coluna 1",fonteHeader));
        tabela.addCell(criarCelula("coluna 2",fonteHeader));
        tabela.addCell(criarCelula("coluna 3",fonteHeader));


        // linha que separa

        String[] linhas = conteudo.toString().split("\n");


        for(String linhaConteudo : linhas){
            tabela.addCell(criarCelula(linhaConteudo,fonteBody));
            tabela.addCell(criarCelula("exemplo 1", fonteBody));
            tabela.addCell(criarCelula("exemplo 2", fonteBody));
        }
        

        document.add(tabela);

        document.close();

        return baos.toByteArray();
    }



       private static PdfPCell criarCelula(String texto, Font fonte) {
        PdfPCell cell = new PdfPCell(new Phrase(texto, fonte));
        cell.setBorder(Rectangle.BOX);
        cell.setPadding(5);
        return cell;
    }


}
