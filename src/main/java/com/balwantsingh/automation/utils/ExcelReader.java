package com.balwantsingh.automation.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {

    public static List<Object[]> readSheet(String resourcePath, String sheetName) {
        List<Object[]> data = new ArrayList<>();
        try (InputStream is = ExcelReader.class.getClassLoader().getResourceAsStream(resourcePath);
             Workbook wb = new XSSFWorkbook(is)) {

            Sheet sheet = wb.getSheet(sheetName);
            int rows = sheet.getPhysicalNumberOfRows();
            int cols = sheet.getRow(0).getPhysicalNumberOfCells();

            // Skip header row (row 0)
            for (int r = 1; r < rows; r++) {
                Row row = sheet.getRow(r);
                Object[] rowData = new Object[cols];
                for (int c = 0; c < cols; c++) {
                    Cell cell = row.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    rowData[c] = getCellValue(cell);
                }
                data.add(rowData);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to read excel: " + resourcePath, e);
        }
        return data;
    }

    private static Object getCellValue(Cell cell) {
        switch (cell.getCellType()) {
            case STRING:  return cell.getStringCellValue();
            case BOOLEAN: return cell.getBooleanCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) return cell.getDateCellValue();
                return cell.getNumericCellValue();
            case BLANK:   return "";
            default:      return cell.toString();
        }
    }
}