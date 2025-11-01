package org.epstesige.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class ExcelExportUtil {

    public static String savePayloadToExcel(Map<String, Object> payload, String folderPath) {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Payload");

        // Ligne d’en-tête
        Row headerRow = sheet.createRow(0);
        int colIndex = 0;
        for (String key : payload.keySet()) {
            Cell cell = headerRow.createCell(colIndex++);
            cell.setCellValue(key);
        }

        // Ligne de valeurs
        Row valueRow = sheet.createRow(1);
        colIndex = 0;
        for (Object value : payload.values()) {
            Cell cell = valueRow.createCell(colIndex++);
            cell.setCellValue(value != null ? value.toString() : "");
        }

        try {
            // Génère un nom de fichier unique
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path dir = Paths.get(folderPath);
            if (!Files.exists(dir)) {
                Files.createDirectories(dir);
            }
            Path filePath = dir.resolve("payload_" + timestamp + ".xlsx");

            FileOutputStream fos = new FileOutputStream(filePath.toFile());
            workbook.write(fos);
            fos.close();
            workbook.close();

            return filePath.toAbsolutePath().toString();

        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de l’écriture du fichier Excel", e);
        }
    }
}
