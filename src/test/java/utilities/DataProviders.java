package utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "LoginData")
    public Object[][] loginData() throws Exception {

        ExcelUtils excel = new ExcelUtils();

        Object[][] data = excel.getExcelData("Sheet1");

        for (Object[] row : data) {
            System.out.println(java.util.Arrays.toString(row));
        }

        return data;
    }
}