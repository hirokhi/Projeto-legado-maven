package br.gov.detran.util;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

public class RodapePaginacao extends PdfPageEventHelper {
    
    Font fonteRodape = new Font(Font.HELVETICA,8);


    @Override
    public void onEndPage(PdfWriter writer, Document document){

        PdfContentByte cb = writer.getDirectContent();

        Phrase rodape = new Phrase("DETRAN-DF - Documento Oficial    Página " + writer.getPageNumber(),fonteRodape);


        ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, rodape, (document.right() - document.left()) / 2 + document.leftMargin(),
            document.bottom() - 10,
            0);


    }


}
