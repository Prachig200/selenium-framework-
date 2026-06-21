package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.*;

public class ExcelUtils {

    private static final String PATH =
            "src/test/resources/testdata.xlsx";

    public Object[][] getExcelData(String sheetName)
            throws Exception {

        FileInputStream fis =
                new FileInputStream(PATH);

        XSSFWorkbook workbook =
                new XSSFWorkbook(fis);

        XSSFSheet sheet =
                workbook.getSheet(sheetName);

        int rows = sheet.getLastRowNum();

        Object[][] data =
                new Object[rows][2];

        for (int i = 1; i <= rows; i++) {

            data[i - 1][0] =
                    sheet.getRow(i)
                            .getCell(0)
                            .toString();

            data[i - 1][1] =
                    sheet.getRow(i)
                            .getCell(1)
                            .toString();
        }

        workbook.close();
        fis.close();

        return data;
    }
    public void writeResult(String sheetName,
                            int rowNum,
                            String result)
            throws Exception {

        FileInputStream fis =
                new FileInputStream(PATH);

        XSSFWorkbook workbook =
                new XSSFWorkbook(fis);

        XSSFSheet sheet =
                workbook.getSheet(sheetName);

        XSSFRow row =
                sheet.getRow(rowNum);

        if (row.getCell(2) == null) {
            row.createCell(2);
        }

        row.getCell(2).setCellValue(result);

        fis.close();

        FileOutputStream fos =
                new FileOutputStream(PATH);

        workbook.write(fos);

        workbook.close();
        fos.close();
    }
}