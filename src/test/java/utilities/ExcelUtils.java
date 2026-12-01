package utilities;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    // Create Excel test data
    public static void createTestData() {

        String filePath = "src/test/resources/TestData.xlsx";

        try (
            XSSFWorkbook workbook = new XSSFWorkbook();
            FileOutputStream outputStream =
                    new FileOutputStream(filePath)
        ) {

            XSSFSheet sheet =
                    workbook.createSheet("LoginData");

            // Header
            sheet.createRow(0).createCell(0)
                    .setCellValue("Username");

            sheet.getRow(0).createCell(1)
                    .setCellValue("Password");

            // Test Data 1
            sheet.createRow(1).createCell(0)
                    .setCellValue("abijithrajp");

            sheet.getRow(1).createCell(1)
                    .setCellValue("Abijith@2026");

            // Test Data 2
            sheet.createRow(2).createCell(0)
                    .setCellValue("abijithrajp1");

            sheet.getRow(2).createCell(1)
                    .setCellValue("Abijith@2026");

            // Test Data 3
            sheet.createRow(3).createCell(0)
                    .setCellValue("abijithrajp2");

            sheet.getRow(3).createCell(1)
                    .setCellValue("Abijith@2026");

            // Write data to Excel
            workbook.write(outputStream);

            System.out.println(
                    "TestData.xlsx created successfully!"
            );

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    // Read data from Excel
    public static String getCellData(int row, int column) {

        String filePath =
                "src/test/resources/TestData.xlsx";

        try (
            XSSFWorkbook workbook =
                    new XSSFWorkbook(filePath)
        ) {

            XSSFSheet sheet =
                    workbook.getSheet("LoginData");

            return sheet.getRow(row)
                    .getCell(column)
                    .getStringCellValue();

        } catch (Exception e) {

            e.printStackTrace();
            return "";
        }
    }
}