package utils;

import java.io.File;
import java.io.FileOutputStream;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

/**
 * UTILITY: DATA READER (GIỐNG TONG_HOP)
 * Tự tạo file mẫu data/login_data.xls gồm 2 test case Login (1 thành công, 1 thất bại) và đọc ra Object[][]
 */
public class DataReader {

    public static Object[][] readLoginXls(String filePath, String sheetName) {
        createSampleLoginXlsIfMissing(filePath, sheetName);
        return ExcelUtils.getSheetData(filePath, sheetName);
    }

    public static void createSampleLoginXlsIfMissing(String filePath, String sheetName) {
        File file = new File(filePath);
        if (file.exists()) {
            return;
        }
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }

        String[] headers = { "username", "password", "expectedResult", "status" };
        String[][] sampleRows = {
            // Test case 1: Đăng nhập thành công
            { "Admin", "admin123", "success", "Pending" },
            // Test case 2: Đăng nhập thất bại (sai mật khẩu)
            { "Admin", "sai_mat_khau_123", "fail", "Pending" }
        };

        try (Workbook workbook = new HSSFWorkbook();
             FileOutputStream fos = new FileOutputStream(file)) {
            Sheet sheet = workbook.createSheet(sheetName);
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.length; i++) {
                headerRow.createCell(i).setCellValue(headers[i]);
            }
            for (int r = 0; r < sampleRows.length; r++) {
                Row dataRow = sheet.createRow(r + 1);
                for (int c = 0; c < sampleRows[r].length; c++) {
                    dataRow.createCell(c).setCellValue(sampleRows[r][c]);
                }
            }
            workbook.write(fos);
        } catch (Exception e) {
            throw new RuntimeException("Không thể tạo file mẫu .xls: " + filePath, e);
        }
    }
}

