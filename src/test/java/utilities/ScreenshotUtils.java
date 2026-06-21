package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenshotUtils {

    public static String captureScreenshot(
            WebDriver driver,
            String testName)
            throws IOException {

        String timestamp =
                new SimpleDateFormat("yyyyMMdd_HHmmss")
                        .format(new Date());

        File screenshot =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

        String folderPath = "screenshots";
        File folder = new File(folderPath);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String filePath =
                folderPath + "/"
                        + testName + "_"
                        + timestamp + ".png";

        FileUtils.copyFile(
                screenshot,
                new File(filePath));

        return filePath;
    }
}