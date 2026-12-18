package utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

/**
 * Tiện ích đọc dữ liệu kiểm thử từ file .csv và tạo/đọc file Excel .xls
 */
public class DataReader {

    /**
     * Đọc toàn bộ các dòng dữ liệu (bỏ qua dòng tiêu đề) từ file .csv
     */
    public static Object[][] readCsv(String filePath) {
        List<Object[]> rows = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_8))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty())
                    continue;
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                String[] values = line.split(",");
                for (int i = 0; i < values.length; i++) {
                    values[i] = values[i].trim();
                }
                rows.add(values);
            }
        } catch (Exception e) {
            throw new RuntimeException("Lỗi đọc file CSV: " + filePath, e);
        }
        return rows.toArray(new Object[0][]);
    }

    /**
     * Đọc dữ liệu từ file Excel .xls thông qua ExcelUtils (tự tạo file mẫu có cột
     * status nếu chưa có)
     */
    public static Object[][] readXls(String filePath, String sheetName) {
        createSampleXlsIfMissing(filePath);
        return ExcelUtils.getSheetData(filePath, sheetName);
    }

    /**
     * Tạo file mẫu users.xls (Excel 97-2003 .xls) gồm cả case đúng và các case dữ liệu sai
     * để kiểm chứng cơ chế ghi log Failed và chụp ảnh màn hình lỗi.
     */
    public static void createSampleXlsIfMissing(String filePath) {
        File file = new File(filePath);
        if (file.exists()) {
            return;
        }
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }
        String[] headers = {
            "name", "email", "password", "day", "month", "year",
            "firstName", "lastName", "company", "address",
            "country", "state", "city", "zipcode", "mobile", "status"
        };
        String[][] sampleRows = {
            // Dòng 1: Dữ liệu hợp lệ -> Passed
            {
                "Tran Thi B", "autotest_xls_01@example.com", "Test@12345", "20", "June", "2001",
                "Tran", "Thi B", "AutoTest Tech", "456 Tran Hung Dao",
                "United States", "Texas", "Austin", "73301", "0912345678", "Pending"
            },
            // Dòng 2: Email sai định dạng (thiếu @) -> Failed ở bước Signup
            {
                "User Sai Email", "email_sai_dinh_dang", "Test@12345", "10", "May", "2000",
                "Pham", "Van Sai", "AutoTest Tech", "789 Nguyen Hue",
                "United States", "Texas", "Austin", "73301", "0912345679", "Pending"
            },
            // Dòng 3: Country không có trong Dropdown ('Atlantis') -> Failed ở bước điền form
            {
                "User Sai Quoc Gia", "autotest_xls_fail@example.com", "Test@12345", "12", "July", "1999",
                "Hoang", "Van Loi", "AutoTest Tech", "101 Ly Thuong Kiet",
                "Atlantis", "Unknown", "Unknown", "70000", "0988888888", "Pending"
            }
        };

        try (Workbook workbook = new HSSFWorkbook();
             FileOutputStream fos = new FileOutputStream(file)) {
            Sheet sheet = workbook.createSheet("Users");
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
