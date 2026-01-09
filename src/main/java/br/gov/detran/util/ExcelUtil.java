package br.gov.detran.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;


public class ExcelUtil {
    
/* 

     public static byte[] gerarExcelMemoria(StringBuffer conteudo) throws Exception {


           HSSFWorkbook workbook = new HSSFWorkbook();
           Sheet sheet = workbook.createSheet("Dados");

           ArrayList<String> linhas = new ArrayList<String>();

            String[] split = conteudo.toString().split("\\r?\\n");
        for (String linha : split) {
            if (!linha.trim().isEmpty()) {
                linhas.add(linha);
            }
        }


           CellStyle style = workbook.createCellStyle();
           style.setBorderBottom(CellStyle.BORDER_THIN);
           style.setBorderTop(CellStyle.BORDER_THIN);
           style.setBorderLeft(CellStyle.BORDER_THIN);
           style.setBorderRight(CellStyle.BORDER_THIN);
           style.setAlignment(CellStyle.ALIGN_CENTER);
           style.setVerticalAlignment(CellStyle.VERTICAL_CENTER);

           ArrayList<String> listaRegistros = new ArrayList<String>();
        

           for (i = 0; i < listaRegistros.length; i++ ){

                String[] valores = linha.split("\\|");
                Row row = sheet.createRow(rowNum++);
             for (int col = 0; col < valores.length; col++) {
                    Cell cell = row.createCell(col);
                    String valor = valores[col].trim();
                    cell.setCellValue(valor.isEmpty() ? "" : valor);
                    cell.setCellStyle(style);
                }
           }


                       for (int col = 0; col < 10; col++) { // Assumindo 9 colunas
                for (int row = 0; row < rowNum; row++) {
                    Row currentRow = sheet.getRow(row);
                    if (currentRow == null) continue;
                    
                    Cell cell = currentRow.getCell(col);
                    String value = (cell != null) ? cell.getStringCellValue() : "";

                    if (!value.isEmpty()) {
                        int mergeStart = row;
                        int mergeEnd = row;

                        // Verificar células abaixo
                        while (mergeEnd + 1 < rowNum) {
                            Row nextRow = sheet.getRow(mergeEnd + 1);
                            if (nextRow == null) break;
                            
                            Cell nextCell = nextRow.getCell(col);
                            String nextValue = (nextCell != null) ? nextCell.getStringCellValue() : "";
                            if (nextValue.isEmpty()) {
                                mergeEnd++;
                            } else {
                                break;
                            }
                        }

                        // Mesclar se necessário
                        if (mergeEnd > mergeStart) {
                            sheet.addMergedRegion(new CellRangeAddress(mergeStart, mergeEnd, col, col));
                            // Reaplicar estilo à célula mesclada
                            Cell firstCell = sheet.getRow(mergeStart).getCell(col);
                            firstCell.setCellStyle(style);
                        }
                    }
                }
            }


    // Autoajustar colunas
            for (int i = 0; i < 9; i++) {
                sheet.autoSizeColumn(i);
            }

            // Salvar arquivo Excel

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            workbook.write(baos);
            workbook.close();

            return baos.toByteArray();



     }


*/

}
