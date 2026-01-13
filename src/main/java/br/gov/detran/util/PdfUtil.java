package br.gov.detran.util;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;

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

import br.gov.detran.model.ClinicaPagCNHSocialDTO;
import br.gov.detran.model.RenachPessoasCNHSocial;
import br.gov.detran.model.ServicoPrestCNHSocial;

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
public static byte[] gerarPdfMemoria(ArrayList<ClinicaPagCNHSocialDTO>  listaClinicas) throws Exception {

    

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

    PdfPCell cellLogo = new PdfPCell(logo);
    cellLogo.setBorder(Rectangle.NO_BORDER);

    PdfPCell cellTexto = new PdfPCell();
    cellTexto.addElement(titulo);
    cellTexto.setBorder(Rectangle.NO_BORDER);

    cabecalho.addCell(cellLogo);
    cabecalho.addCell(cellTexto);

    document.add(cabecalho);

    //linha que separa
    document.add(new Paragraph(" "));
    LineSeparator line = new LineSeparator();
    document.add(line);
    document.add(new Paragraph(" "));
    Double valorTotalMedico = 0.0;
    int quantTotalMedico = 0;
    Double valorTotalPsico = 0.0;
    int quantTotalPsico = 0;

    // dados
    for(int i = 0; i < listaClinicas.size(); i++) {
        
        PdfPTable tabelaCredenciada = new PdfPTable(3);
        tabelaCredenciada.setWidthPercentage(100);
        tabelaCredenciada.setWidths(new int[]{2,2,2});
        

        //cabecalho da tabela de dados
        String nomeClinica = listaClinicas.get(i).getNome();
        String cnpjClinca =  listaClinicas.get(i).getCnpj();   
        HashMap<String,RenachPessoasCNHSocial> listaPessoas = listaClinicas.get(i).retornaListaRenachPessoas();

        Font fonteHeaderEmpresa = new Font(Font.HELVETICA,12,Font.BOLD);
        Font fonteBodyEmpresa = new Font(Font.HELVETICA,12);

        tabelaCredenciada.addCell(criarCelulaCredenciada("Credenciada: " + nomeClinica,fonteHeaderEmpresa));
        tabelaCredenciada.addCell(criarCelulaBranca("CNPJ: " + cnpjClinca,fonteHeaderEmpresa));
        tabelaCredenciada.addCell(criarCelulaBranca("",fonteHeaderEmpresa));
        document.add(tabelaCredenciada);
        
        Font fonteHeader = new Font(Font.HELVETICA,10,Font.NORMAL);
        Font fonteBody = new Font(Font.HELVETICA,10);
        PdfPTable tabela = new PdfPTable(4);
        tabela.setWidthPercentage(100);
        tabela.setWidths(new int[]{2,2,2,2});
        

        // declaratorio de campos
        tabela.addCell(criarCelulaNomeCampos("Servico Realizado",fonteHeader));
        tabela.addCell(criarCelulaNomeCampos("Valor Unitario",fonteHeader));
        tabela.addCell(criarCelulaNomeCampos("Quantidade Total",fonteHeader));
        tabela.addCell(criarCelulaNomeCampos("Valor Total",fonteHeader));

        document.add(tabela);
        
        for(String chave : listaPessoas.keySet()) {
            RenachPessoasCNHSocial pessoa = listaPessoas.get(chave);
            String nomePessoa = pessoa.getNome();
            String renachPessoa = pessoa.getRenach();
            String edicao = pessoa.getEdicao();

            ArrayList<ServicoPrestCNHSocial> listaServico = pessoa.retornaListaServico();

            for(ServicoPrestCNHSocial servico : listaServico) {
                Font fonteHeaderServico = new Font(Font.HELVETICA,10,Font.NORMAL);
                Font fonteBodyServico = new Font(Font.HELVETICA,10);
                PdfPTable tabelaServico = new PdfPTable(4);
                tabelaServico.setWidthPercentage(100);
                tabelaServico.setWidths(new int[]{2,2,2,2});
                
                tabelaServico.addCell(criarCelula(servico.getNomeServico(),fonteHeaderServico));
                tabelaServico.addCell(criarCelula("R$ " + servico.getValorUnitario(),fonteHeaderServico));
                tabelaServico.addCell(criarCelula(servico.getQuantidade(),fonteHeaderServico));
                tabelaServico.addCell(criarCelula("R$ " + servico.getValorTotal(),fonteHeaderServico));
                document.add(tabelaServico);

                if("Medico".equals(servico.getNomeServico())){
                    quantTotalMedico += Integer.valueOf(servico.getQuantidade().replace(".","").replace(",", "."));
                    valorTotalMedico += Double.valueOf(servico.getValorTotal().replace(".","").replace(",", "."));
                }
                if("Psico".equals(servico.getNomeServico())){
                    quantTotalPsico += Integer.valueOf(servico.getQuantidade().replace(".","").replace(",", "."));
                    valorTotalPsico += Double.valueOf(servico.getValorTotal().replace(".","").replace(",", "."));
                }
                PdfPTable tabelaRenach = new PdfPTable(3);
                tabelaRenach.setWidthPercentage(100);
                tabelaRenach.setWidths(new int[]{2,2,2});

                tabelaRenach.addCell(criarCelulaNomeRenach("Renach",fonteHeaderServico));
                tabelaRenach.addCell(criarCelulaNomeRenach("Nome",fonteHeaderServico));
                tabelaRenach.addCell(criarCelulaNomeRenach("Edicao",fonteHeaderServico));
                
                tabelaRenach.addCell(criarCelula(renachPessoa,fonteHeaderServico));
                tabelaRenach.addCell(criarCelula(nomePessoa,fonteHeaderServico));
                tabelaRenach.addCell(criarCelula(edicao,fonteHeaderServico));
                
                document.add(tabelaRenach);
            }
            
           
        }
         // linha que separa
            document.add(new Paragraph(" "));
            LineSeparator lineSeparator = new LineSeparator();
            document.add(lineSeparator);
           // document.add(new Paragraph(" "));
    

        Font fonteHeaderTotalizador = new Font(Font.HELVETICA,10,Font.NORMAL);
        Font fonteBodyTotalizador = new Font(Font.HELVETICA,10);
        PdfPTable tabelaTotalizador = new PdfPTable(3);
        tabelaTotalizador.setWidthPercentage(100);
        tabelaTotalizador.setWidths(new int[]{2,2,2});
        tabelaTotalizador.addCell(criarCelulaSemBorda("", fonteBodyTotalizador));
        tabelaTotalizador.addCell(criarCelulaSemBorda("Totalizador Quantidade Medico:",fonteBodyTotalizador));
        tabelaTotalizador.addCell(criarCelulaSemBorda( "R$ " + quantTotalMedico,fonteHeaderTotalizador ));
        tabelaTotalizador.addCell(criarCelulaSemBorda("", fonteBodyTotalizador));
        tabelaTotalizador.addCell(criarCelulaSemBorda("Totalizador Valor Medico:",fonteBodyTotalizador));
        tabelaTotalizador.addCell(criarCelulaSemBorda("R$ " + valorTotalMedico,fonteHeaderTotalizador ));
        tabelaTotalizador.addCell(criarCelulaSemBorda("", fonteBodyTotalizador));
        tabelaTotalizador.addCell(criarCelulaSemBorda("Totalizador Quantidade Psico:",fonteBodyTotalizador));
        tabelaTotalizador.addCell(criarCelulaSemBorda("R$ " + quantTotalPsico,fonteBodyTotalizador) );
        tabelaTotalizador.addCell(criarCelulaSemBorda("", fonteBodyTotalizador));
        tabelaTotalizador.addCell(criarCelulaSemBorda("Totalizador Valor Psico:",fonteBodyTotalizador));
        tabelaTotalizador.addCell(criarCelulaSemBorda("R$ " + valorTotalPsico,fonteHeaderTotalizador ));
        document.add(tabelaTotalizador);
        
    }// fim do for da lista clinicas

    
    document.close();
    return baos.toByteArray();
}



       private static PdfPCell criarCelula(String texto, Font fonte) {
        PdfPCell cell = new PdfPCell(new Phrase(texto, fonte));
        cell.setBorder(Rectangle.BOX);
        cell.setPadding(5);
        return cell;
    }
    
       private static PdfPCell criarCelulaBranca(String texto, Font fonte) {
        PdfPCell cell = new PdfPCell(new Phrase(texto, fonte));
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPadding(5);
        return cell;
    }
    private static PdfPCell criarCelulaCredenciada(String texto, Font fonte) {
        PdfPCell cell = new PdfPCell(new Phrase(texto, fonte));
         Color cinzaClaro = new Color(220, 220, 220);
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPadding(5);
        cell.setBackgroundColor(cinzaClaro);
        return cell;
    }
    private static PdfPCell criarCelulaNomeRenach(String texto, Font fonte) {
        PdfPCell cell = new PdfPCell(new Phrase(texto, fonte));
         Color cinzaClaro = new Color(220, 220, 220);
        cell.setBorder(Rectangle.BOX);
        cell.setPadding(5);
        cell.setBackgroundColor(cinzaClaro);
        return cell;
    }

    private static PdfPCell criarCelulaNomeCampos(String texto, Font fonte) {
        PdfPCell cell = new PdfPCell(new Phrase(texto, fonte));
        Color cinzaEscuro60 = new Color(180, 180, 180);
        //cell.setBorder(Rectangle.BOX);
        cell.setPadding(5);
        cell.setBackgroundColor(cinzaEscuro60);
        return cell;
    }

    private static PdfPCell criarCelulaSemBorda(String texto, Font fonte) {
        PdfPCell cell = new PdfPCell(new Phrase(texto, fonte));
        Color cinzaEscuro60 = new Color(180, 180, 180);
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPadding(5);
        cell.setBackgroundColor(cinzaEscuro60);
        return cell;
    }

}
