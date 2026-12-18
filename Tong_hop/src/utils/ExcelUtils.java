package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * ==============================================================================
 * TÍCH HỢP BUỔI 9 - UTILITY: EXCEL UTILS (APACHE POI)
 * Hỗ trợ đọc cả .xls và .xlsx bằng WorkbookFactory, đồng thời GHI kết quả
 * (Passed màu xanh / Failed màu đỏ) ngược lại vào file Excel!
 * ==============================================================================
 */
public class ExcelUtils {

    private static final DataFormatter formatter = new DataFormatter();

    /**
     * Đọc toàn bộ dữ liệu của một Sheet thành mảng Object[][] cho @DataProvider (bỏ
     * qua dòng header 0).
     */
    public static Object[][] getSheetData(String filePath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(new File(filePath));
                Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                sheet = workbook.getSheetAt(0);
            }

            int rowCount = sheet.getPhysicalNumberOfRows();
            if (rowCount <= 1) {
                return new Object[0][0];
            }

            int colCount = sheet.getRow(0).getPhysicalNumberOfCells();
            Object[][] data = new Object[rowCount - 1][colCount];

            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {
                    Cell cell = (row != null) ? row.getCell(j) : null;
                    data[i - 1][j] = (cell != null) ? formatter.formatCellValue(cell).trim() : "";
                }
            }
            return data;
        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi đọc file Excel: " + filePath, e);
        }
    }

    /**
     * Ghi kết quả kiểm thử (Passed / Failed) vào ô xác định và tô màu trực tiếp
     * trong Excel.
     */
    public static synchronized void setCellData(String filePath, String sheetName, int rowNum, int colNum,
            String value) {
        Workbook workbook;
        // 1. Đọc file lên RAM rồi đóng ngay luồng đọc fis
        try (FileInputStream fis = new FileInputStream(filePath)) {
            workbook = WorkbookFactory.create(fis);
        } catch (Exception e) {
            System.err.println("Lỗi khi đọc file Excel: " + e.getMessage());
            return;
        }

        // 2. Sửa ô và ghi xuống file (xong tự động đóng cả workbook lẫn fos)
        try (workbook) {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null)
                sheet = workbook.getSheetAt(0);

            Row row = sheet.getRow(rowNum);
            if (row == null)
                row = sheet.createRow(rowNum);

            Cell cell = row.getCell(colNum);
            if (cell == null)
                cell = row.createCell(colNum);
            cell.setCellValue(value);

            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }
        } catch (Exception e) {
            System.err.println("Lỗi khi ghi kết quả vào Excel: " + e.getMessage());
        }
    }
}
