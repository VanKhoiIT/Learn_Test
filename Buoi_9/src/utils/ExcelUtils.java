package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 9 - UTILITY: EXCEL UTILS (APACHE POI)
 * Đóng gói việc đọc dữ liệu tham số (@DataProvider) và ghi kết quả kiểm thử ra Excel
 * ==============================================================================
 */
public class ExcelUtils {

    private static final DataFormatter formatter = new DataFormatter();

    /**
     * Đọc toàn bộ dữ liệu của một Sheet thành mảng hai chiều Object[][]
     * dùng cho @DataProvider của TestNG (bỏ qua dòng tiêu đề header 0).
     */
    public static Object[][] getSheetData(String filePath, String sheetName) {
        Object[][] data = null;
        try (FileInputStream fis = new FileInputStream(new File(filePath));
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Không tìm thấy Sheet: " + sheetName + " trong file: " + filePath);
            }

            int rowCount = sheet.getPhysicalNumberOfRows();
            if (rowCount <= 1) {
                return new Object[0][0];
            }

            int colCount = sheet.getRow(0).getPhysicalNumberOfCells();
            data = new Object[rowCount - 1][colCount];

            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {
                    if (row != null) {
                        Cell cell = row.getCell(j);
                        data[i - 1][j] = (cell != null) ? formatter.formatCellValue(cell).trim() : "";
                    } else {
                        data[i - 1][j] = "";
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi đọc file Excel: " + e.getMessage());
            e.printStackTrace();
        }
        return data;
    }

    /**
     * Ghi kết quả kiểm thử (Passed / Failed) vào một ô xác định trong file Excel
     */
    public static synchronized void setCellData(String filePath, String sheetName, int rowNum, int colNum, String value) {
        File file = new File(filePath);
        Workbook workbook = null;
        try (FileInputStream fis = new FileInputStream(file)) {
            workbook = WorkbookFactory.create(fis);
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                sheet = workbook.createSheet(sheetName);
            }

            Row row = sheet.getRow(rowNum);
            if (row == null) {
                row = sheet.createRow(rowNum);
            }

            Cell cell = row.getCell(colNum);
            if (cell == null) {
                cell = row.createCell(colNum);
            }

            cell.setCellValue(value);

            // Định dạng màu sắc cho kết quả
            CellStyle style = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            if ("Passed".equalsIgnoreCase(value)) {
                font.setColor(IndexedColors.GREEN.getIndex());
            } else if ("Failed".equalsIgnoreCase(value)) {
                font.setColor(IndexedColors.RED.getIndex());
            }
            style.setFont(font);
            cell.setCellStyle(style);

            try (FileOutputStream fos = new FileOutputStream(file)) {
                workbook.write(fos);
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi ghi dữ liệu ra file Excel: " + e.getMessage());
        } finally {
            if (workbook != null) {
                try {
                    workbook.close();
                } catch (IOException ignored) {}
            }
        }
    }
}
